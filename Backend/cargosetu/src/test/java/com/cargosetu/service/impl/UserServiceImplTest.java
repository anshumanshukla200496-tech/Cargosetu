

package com.cargosetu.service.impl;

import com.cargosetu.dto.RegisterRequest;
import com.cargosetu.entity.User;
import com.cargosetu.enums.UserRole;
import com.cargosetu.exception.DuplicateResourceException;
import com.cargosetu.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    private RegisterRequest request;

    @BeforeEach
    void setUp() {

        request = new RegisterRequest();

        request.setFullName("Rahul Verma");
        request.setEmail("rahul@example.com");
        request.setPhoneNumber("8765432190");
        request.setPassword("Rahul@2026");
    }

    @Test
    void registerUserSuccessfully() {

        when(userRepository.existsByEmail(any()))
                .thenReturn(false);

        when(userRepository.existsByPhoneNumber(any()))
                .thenReturn(false);

        when(passwordEncoder.encode(any()))
                .thenReturn("hashed_password");

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        User savedUser = userService.registerUser(request);

        assertNotNull(savedUser);
        assertEquals("Rahul Verma", savedUser.getFullName());
        assertEquals("rahul@example.com", savedUser.getEmail());
        assertEquals("hashed_password", savedUser.getPasswordHash());
        assertEquals(UserRole.CUSTOMER, savedUser.getRole());

        verify(userRepository).save(any(User.class));
        verify(passwordEncoder).encode("Rahul@2026");
    }


    @Test
    void registerUserShouldThrowExceptionWhenEmailAlreadyExists() {

        when(userRepository.existsByEmail("rahul@example.com"))
                .thenReturn(true);

        DuplicateResourceException exception =
                assertThrows(
                        DuplicateResourceException.class,
                        () -> userService.registerUser(request)
                );

        assertEquals(
                "Email is already registered",
                exception.getMessage()
        );

        verify(userRepository, never()).save(any(User.class));

        verify(userRepository, never()).existsByPhoneNumber(any());
    }


    @Test
    void registerUserShouldThrowExceptionWhenPhoneAlreadyExists() {

        when(userRepository.existsByEmail("rahul@example.com"))
                .thenReturn(false);

        when(userRepository.existsByPhoneNumber("8765432190"))
                .thenReturn(true);

        DuplicateResourceException exception =
                assertThrows(
                        DuplicateResourceException.class,
                        () -> userService.registerUser(request)
                );

        assertEquals(
                "Phone number is already registered",
                exception.getMessage()
        );

        verify(userRepository, never()).save(any(User.class));

        verify(passwordEncoder, never()).encode(any());
    }

    @Test
    void registerUserShouldNormalizeEmail() {

        request.setEmail("  RAHUL@EXAMPLE.COM  ");

        when(userRepository.existsByEmail("rahul@example.com"))
                .thenReturn(false);

        when(userRepository.existsByPhoneNumber("8765432190"))
                .thenReturn(false);

        when(passwordEncoder.encode(any()))
                .thenReturn("hashed_password");

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        User savedUser = userService.registerUser(request);

        assertEquals("rahul@example.com", savedUser.getEmail());

        verify(userRepository).existsByEmail("rahul@example.com");
    }

    @Test
    void registerUserShouldHashPasswordBeforeSaving() {

        when(userRepository.existsByEmail(any()))
                .thenReturn(false);

        when(userRepository.existsByPhoneNumber(any()))
                .thenReturn(false);

        when(passwordEncoder.encode("Rahul@2026"))
                .thenReturn("$2a$12$hashedPasswordExample");

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        User savedUser = userService.registerUser(request);

        assertNotEquals(
                request.getPassword(),
                savedUser.getPasswordHash()
        );

        assertEquals(
                "$2a$12$hashedPasswordExample",
                savedUser.getPasswordHash()
        );

        verify(passwordEncoder).encode("Rahul@2026");
    }

    @Test
    void getUserByIdShouldReturnUserWhenExists() {

        User user = new User();
        user.setId(1L);
        user.setFullName("Rahul Verma");
        user.setEmail("rahul@example.com");

        when(userRepository.findById(1L))
                .thenReturn(java.util.Optional.of(user));

        java.util.Optional<User> result =
                userService.getUserById(1L);

        assertTrue(result.isPresent());
        assertEquals("Rahul Verma", result.get().getFullName());
        assertEquals("rahul@example.com", result.get().getEmail());

        verify(userRepository).findById(1L);
    }

    @Test
    void getUserByIdShouldReturnEmptyWhenUserDoesNotExist() {

        when(userRepository.findById(99L))
                .thenReturn(java.util.Optional.empty());

        java.util.Optional<User> result =
                userService.getUserById(99L);

        assertTrue(result.isEmpty());

        verify(userRepository).findById(99L);
    }

    @Test
    void getAllUsersShouldReturnAllUsers() {

        User user1 = new User();
        user1.setId(1L);
        user1.setFullName("Rahul Verma");

        User user2 = new User();
        user2.setId(2L);
        user2.setFullName("Amit Kumar");

        when(userRepository.findAll())
                .thenReturn(java.util.List.of(user1, user2));

        java.util.List<User> result = userService.getAllUsers();

        assertEquals(2, result.size());
        assertEquals("Rahul Verma", result.get(0).getFullName());
        assertEquals("Amit Kumar", result.get(1).getFullName());

        verify(userRepository).findAll();
    }


    @Test
    void getUserByEmailShouldReturnUserWhenExists() {

        User user = new User();
        user.setId(1L);
        user.setFullName("Rahul Verma");
        user.setEmail("rahul@example.com");

        when(userRepository.findByEmail("rahul@example.com"))
                .thenReturn(java.util.Optional.of(user));

        java.util.Optional<User> result =
                userService.getUserByEmail("rahul@example.com");

        assertTrue(result.isPresent());
        assertEquals("Rahul Verma", result.get().getFullName());

        verify(userRepository).findByEmail("rahul@example.com");
    }

}


