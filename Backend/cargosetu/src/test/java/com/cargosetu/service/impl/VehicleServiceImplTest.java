
package com.cargosetu.service.impl;

import com.cargosetu.exception.DuplicateResourceException;
import com.cargosetu.exception.ResourceNotFoundException;
import com.cargosetu.repository.VehicleRepository;
import com.cargosetu.repository.DriverProfileRepository;
import com.cargosetu.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.cargosetu.dto.VehicleRequest;
import com.cargosetu.dto.VehicleResponse;
import com.cargosetu.entity.DriverProfile;
import com.cargosetu.entity.User;
import com.cargosetu.entity.Vehicle;
import com.cargosetu.enums.UserRole;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehicleServiceImplTest {

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    @Mock
    private VehicleRepository vehicleRepository;

    @Mock
    private DriverProfileRepository driverProfileRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private VehicleServiceImpl vehicleService;

    @Test
    void testClassShouldLoad() {
        assertNotNull(vehicleService);
    }

    @Test
    void registerVehicle_ShouldReturnVehicleResponse_WhenValidRequest() {

        // Arrange: Set authenticated user
        User user = new User();
        user.setId(10L);
        user.setEmail("aarav.driver@test.com");
        user.setRole(UserRole.DRIVER);
        user.setActive(true);

        var authentication =
                UsernamePasswordAuthenticationToken.authenticated(
                        "aarav.driver@test.com",
                        null,
                        java.util.Collections.emptyList()
                );

        SecurityContextHolder.getContext()
                .setAuthentication(authentication);

        DriverProfile driver = new DriverProfile();
        driver.setId(1L);
        driver.setUser(user);

        VehicleRequest request = new VehicleRequest(
                "UP32AB1234",
                com.cargosetu.enums.VehicleType.MINI_TRUCK,
                new BigDecimal("750"),
                "Tata Ace Gold",
                false
        );

        when(userRepository.findByEmail("aarav.driver@test.com"))
                .thenReturn(Optional.of(user));

        when(driverProfileRepository.findByUserId(10L))
                .thenReturn(Optional.of(driver));

        when(vehicleRepository.existsByVehicleNumber("UP32AB1234"))
                .thenReturn(false);

        when(vehicleRepository.save(any(Vehicle.class)))
                .thenAnswer(invocation -> {
                    Vehicle vehicle = invocation.getArgument(0);
                    vehicle.setId(101L);
                    return vehicle;
                });

        // Act
        VehicleResponse response =
                vehicleService.registerVehicle(request);

        // Assert
        assertNotNull(response);
        assertEquals(101L, response.id());
        assertEquals("UP32AB1234", response.vehicleNumber());
        assertEquals("Tata Ace Gold", response.vehicleModel());

        verify(vehicleRepository, times(1))
                .save(any(Vehicle.class));
    }

    @Test
    void registerVehicle_ShouldThrowException_WhenVehicleNumberAlreadyExists() {

        User user = new User();
        user.setId(10L);
        user.setEmail("aarav.driver@test.com");
        user.setRole(UserRole.DRIVER);
        user.setActive(true);

        var authentication =
                UsernamePasswordAuthenticationToken.authenticated(
                        "aarav.driver@test.com",
                        null,
                        java.util.Collections.emptyList()
                );

        SecurityContextHolder.getContext()
                .setAuthentication(authentication);

        DriverProfile driver = new DriverProfile();
        driver.setId(1L);
        driver.setUser(user);

        VehicleRequest request = new VehicleRequest(
                "UP32AB1234",
                com.cargosetu.enums.VehicleType.MINI_TRUCK,
                new BigDecimal("750"),
                "Tata Ace Gold",
                false
        );

        when(userRepository.findByEmail("aarav.driver@test.com"))
                .thenReturn(Optional.of(user));

        when(driverProfileRepository.findByUserId(10L))
                .thenReturn(Optional.of(driver));

        when(vehicleRepository.existsByVehicleNumber("UP32AB1234"))
                .thenReturn(true);

        assertThrows(
                DuplicateResourceException.class,
                () -> vehicleService.registerVehicle(request)
        );

        verify(vehicleRepository, never())
                .save(any(Vehicle.class));
    }

    @Test
    void getVehicleById_ShouldThrowException_WhenVehicleBelongsToAnotherDriver() {

        // Arrange
        User rohan = new User();
        rohan.setId(12L);
        rohan.setEmail("rohan.driver@test.com");
        rohan.setRole(UserRole.DRIVER);
        rohan.setActive(true);

        var authentication =
                UsernamePasswordAuthenticationToken.authenticated(
                        "rohan.driver@test.com",
                        null,
                        java.util.Collections.emptyList()
                );

        SecurityContextHolder.getContext()
                .setAuthentication(authentication);

        DriverProfile rohanProfile = new DriverProfile();
        rohanProfile.setId(2L);
        rohanProfile.setUser(rohan);

        when(userRepository.findByEmail("rohan.driver@test.com"))
                .thenReturn(Optional.of(rohan));

        when(driverProfileRepository.findByUserId(12L))
                .thenReturn(Optional.of(rohanProfile));

        when(vehicleRepository.findByIdAndDriver_User_Id(1L, 12L))
                .thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(
                ResourceNotFoundException.class,
                () -> vehicleService.getVehicleById(1L)
        );

        verify(vehicleRepository, times(1))
                .findByIdAndDriver_User_Id(1L, 12L);
    }

    @Test
    void registerVehicle_ShouldThrowAccessDeniedException_WhenUserIsNotDriver() {

        User customer = new User();
        customer.setId(15L);
        customer.setEmail("customer@test.com");
        customer.setRole(UserRole.CUSTOMER);
        customer.setActive(true);

        var authentication =
                UsernamePasswordAuthenticationToken.authenticated(
                        "customer@test.com",
                        null,
                        java.util.Collections.emptyList()
                );

        SecurityContextHolder.getContext()
                .setAuthentication(authentication);

        when(userRepository.findByEmail("customer@test.com"))
                .thenReturn(Optional.of(customer));

        VehicleRequest request = new VehicleRequest(
                "UP32XY9876",
                com.cargosetu.enums.VehicleType.MINI_TRUCK,
                new BigDecimal("750"),
                "Tata Ace Gold",
                false
        );

        assertThrows(
                org.springframework.security.access.AccessDeniedException.class,
                () -> vehicleService.registerVehicle(request)
        );

        verifyNoInteractions(driverProfileRepository);
        verify(vehicleRepository, never()).save(any(Vehicle.class));
    }

    @Test
    void registerVehicle_ShouldThrowResourceNotFoundException_WhenDriverProfileMissing() {

        User driver = new User();
        driver.setId(20L);
        driver.setEmail("missing.driver@test.com");
        driver.setRole(UserRole.DRIVER);
        driver.setActive(true);

        var authentication =
                UsernamePasswordAuthenticationToken.authenticated(
                        "missing.driver@test.com",
                        null,
                        java.util.Collections.emptyList()
                );

        SecurityContextHolder.getContext()
                .setAuthentication(authentication);

        when(userRepository.findByEmail("missing.driver@test.com"))
                .thenReturn(Optional.of(driver));

        when(driverProfileRepository.findByUserId(20L))
                .thenReturn(Optional.empty());

        VehicleRequest request = new VehicleRequest(
                "UP32ZZ1234",
                com.cargosetu.enums.VehicleType.MINI_TRUCK,
                new BigDecimal("750"),
                "Tata Ace Gold",
                false
        );

        assertThrows(
                ResourceNotFoundException.class,
                () -> vehicleService.registerVehicle(request)
        );

        verify(vehicleRepository, never()).save(any(Vehicle.class));
    }
}