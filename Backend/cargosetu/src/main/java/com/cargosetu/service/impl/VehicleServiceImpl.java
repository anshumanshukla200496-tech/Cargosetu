
package com.cargosetu.service.impl;

import com.cargosetu.dto.VehicleRequest;
import com.cargosetu.dto.VehicleResponse;
import com.cargosetu.entity.DriverProfile;
import com.cargosetu.entity.User;
import com.cargosetu.entity.Vehicle;
import com.cargosetu.enums.UserRole;
import com.cargosetu.exception.DuplicateResourceException;
import com.cargosetu.exception.ResourceNotFoundException;
import com.cargosetu.repository.DriverProfileRepository;
import com.cargosetu.repository.UserRepository;
import com.cargosetu.repository.VehicleRepository;
import com.cargosetu.service.VehicleService;
import org.springframework.security.access.AccessDeniedException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
public class VehicleServiceImpl implements VehicleService {

    private static final Logger log =
            LoggerFactory.getLogger(VehicleServiceImpl.class);

    private final VehicleRepository vehicleRepository;
    private final DriverProfileRepository driverProfileRepository;
    private final UserRepository userRepository;

    public VehicleServiceImpl(
            VehicleRepository vehicleRepository,
            DriverProfileRepository driverProfileRepository,
            UserRepository userRepository) {

        this.vehicleRepository = vehicleRepository;
        this.driverProfileRepository = driverProfileRepository;
        this.userRepository = userRepository;
    }

    // Get authenticated user
    private User getAuthenticatedUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null ||
                !authentication.isAuthenticated()) {
            throw new IllegalStateException("User is not authenticated");
        }

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
    }

    // Get authenticated driver's profile
    private DriverProfile getCurrentDriver() {

        User user = getAuthenticatedUser();

        if (!user.isActive()) {
            throw new AccessDeniedException(
                    "Inactive users cannot manage vehicles");
        }

        if (user.getRole() != UserRole.DRIVER) {
            throw new AccessDeniedException(
                    "Only drivers can manage vehicles");
        }

        return driverProfileRepository.findByUserId(user.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Driver profile not found"));
    }

    @Override
    @Transactional
    public VehicleResponse registerVehicle(VehicleRequest request) {

        log.info("Vehicle registration process started");

        DriverProfile driver = getCurrentDriver();

        String vehicleNumber = request.vehicleNumber()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (vehicleRepository.existsByVehicleNumber(vehicleNumber)) {
            log.warn("Vehicle registration failed: duplicate vehicle number");

            throw new DuplicateResourceException(
                    "Vehicle number is already registered");
        }

        Vehicle vehicle = new Vehicle();

        vehicle.setDriver(driver);
        vehicle.setVehicleNumber(vehicleNumber);
        vehicle.setVehicleType(request.vehicleType());
        vehicle.setCapacityKg(request.capacityKg());
        vehicle.setVehicleModel(request.vehicleModel().trim());
        vehicle.setAllIndiaPermit(request.allIndiaPermit());
        vehicle.setActive(true);

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        log.info("Vehicle registered successfully. Vehicle ID: {}",
                savedVehicle.getId());

        return mapToResponse(savedVehicle);
    }


    @Override
    @Transactional(readOnly = true)
    public VehicleResponse getVehicleById(Long vehicleId) {

        // Fetch authenticated driver's profile once
        DriverProfile driver = getCurrentDriver();

        Long userId = driver.getUser().getId();

        // Find vehicle belonging to this driver
        Vehicle vehicle = vehicleRepository
                .findByIdAndDriver_User_Id(vehicleId, userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Vehicle not found with id: " + vehicleId
                        ));

        return mapToResponse(vehicle);
    }


    @Override
    @Transactional(readOnly = true)
    public List<VehicleResponse> getMyVehicles() {

        DriverProfile driver = getCurrentDriver();

        List<Vehicle> vehicles =
                vehicleRepository.findByDriver_User_Id(
                        driver.getUser().getId());

        return vehicles.stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Convert Vehicle entity into response DTO
    private VehicleResponse mapToResponse(Vehicle vehicle) {

        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getVehicleNumber(),
                vehicle.getVehicleType(),
                vehicle.getCapacityKg(),
                vehicle.getVehicleModel(),
                vehicle.getAllIndiaPermit(),
                vehicle.getActive(),
                vehicle.getCreatedAt()
        );
    }
}
