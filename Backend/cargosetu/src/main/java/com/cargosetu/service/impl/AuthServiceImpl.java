
package com.cargosetu.service.impl;

import com.cargosetu.dto.LoginRequest;
import com.cargosetu.dto.LoginResponse;
import com.cargosetu.dto.UserResponse;
import com.cargosetu.entity.User;
import com.cargosetu.repository.UserRepository;
import com.cargosetu.security.JwtService;
import com.cargosetu.service.AuthService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;

    public AuthServiceImpl(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            UserRepository userRepository) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        // 1. Authenticate email and password
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // 2. Retrieve authenticated user
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new IllegalStateException("Authenticated user not found")
                );

        // 3. Generate JWT
        String token = jwtService.generateToken(user.getEmail());

        // 4. Prepare public user information
        UserResponse userResponse = new UserResponse();

        userResponse.setId(user.getId());
        userResponse.setFullName(user.getFullName());
        userResponse.setEmail(user.getEmail());
        userResponse.setPhoneNumber(user.getPhoneNumber());
        userResponse.setRole(user.getRole());
        userResponse.setActive(user.isActive());

        // 5. Prepare login response
        LoginResponse response = new LoginResponse();

        response.setAccessToken(token);
        response.setTokenType("Bearer");
        response.setExpiresIn(jwtService.getJwtExpirationSeconds());
        response.setUser(userResponse);

        return response;
    }
}
