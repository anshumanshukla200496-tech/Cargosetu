
package com.cargosetu.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.cargosetu.dto.RegisterRequest;
import com.cargosetu.entity.User;
import com.cargosetu.enums.UserRole;
import com.cargosetu.exception.DuplicateResourceException;
import com.cargosetu.repository.UserRepository;
import com.cargosetu.service.UserService;
import com.cargosetu.dto.UserResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private static final Logger log =
            LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email.trim().toLowerCase());
    }

    @Override
    @Transactional
    public User registerUser(RegisterRequest request) {
        log.info("User registration process started");
        String email = request.getEmail().trim().toLowerCase();
        String phoneNumber = request.getPhoneNumber().trim();

        if (userRepository.existsByEmail(email)) {
            log.warn("Registration failed: duplicate email");
            throw new DuplicateResourceException(
                    "Email is already registered"
            );
        }

        if (userRepository.existsByPhoneNumber(phoneNumber)) {
            log.warn("Registration failed: duplicate phone number");
            throw new DuplicateResourceException(
                    "Phone number is already registered"
            );
        }

        User user = new User();

        user.setFullName(request.getFullName().trim());
        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);

        user.setPasswordHash(
                passwordEncoder.encode(request.getPassword())
        );

        user.setRole(UserRole.CUSTOMER);
        user.setActive(true);

        User savedUser = userRepository.save(user);

        log.info("User registered successfully. User ID: {}",
                savedUser.getId());

        return savedUser;
    }

    @Override
    public UserResponse getCurrentUser() {

        // Get currently authenticated user
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        // Find user in database
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        // Convert User entity into UserResponse DTO
        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setPhoneNumber(user.getPhoneNumber());
        response.setRole(user.getRole());
        response.setActive(user.isActive());

        return response;
    }
}
