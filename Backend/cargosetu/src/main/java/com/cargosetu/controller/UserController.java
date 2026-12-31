
package com.cargosetu.controller;

import com.cargosetu.dto.RegisterRequest;
import com.cargosetu.entity.User;
import com.cargosetu.service.UserService;
import com.cargosetu.dto.UserResponse;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(
            @Valid @RequestBody RegisterRequest request) {

        User registeredUser = userService.registerUser(request);

        UserResponse response = new UserResponse();

        response.setId(registeredUser.getId());
        response.setFullName(registeredUser.getFullName());
        response.setEmail(registeredUser.getEmail());
        response.setPhoneNumber(registeredUser.getPhoneNumber());
        response.setRole(registeredUser.getRole());
        response.setActive(registeredUser.isActive());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser() {

        UserResponse response = userService.getCurrentUser();

        return ResponseEntity.ok(response);
    }
}
