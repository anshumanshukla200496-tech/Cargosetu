

package com.cargosetu.controller;

import com.cargosetu.dto.RegisterRequest;
import com.cargosetu.entity.User;
import com.cargosetu.enums.UserRole;
import com.cargosetu.exception.GlobalExceptionHandler;
import com.cargosetu.service.UserService;
import com.cargosetu.security.JwtService;


import org.junit.jupiter.api.Test;

import com.cargosetu.exception.DuplicateResourceException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.cargosetu.security.CustomUserDetailsService;
@WebMvcTest(UserController.class)
@Import(GlobalExceptionHandler.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;



    @MockitoBean
    private UserService userService;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private CustomUserDetailsService customUserDetailsService;


    @Test
    void registerUserShouldReturnCreated() throws Exception {

        User user = new User();

        user.setId(1L);
        user.setFullName("Rahul Verma");
        user.setEmail("rahul@example.com");
        user.setPhoneNumber("8765432190");
        user.setPasswordHash("hashed_password");
        user.setRole(UserRole.CUSTOMER);
        user.setActive(true);

        when(userService.registerUser(any(RegisterRequest.class)))
                .thenReturn(user);

        mockMvc.perform(post("/api/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "fullName": "Rahul Verma",
                                "email": "rahul@example.com",
                                "phoneNumber": "8765432190",
                                "password": "Rahul@2026"
                            }
                            """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName").value("Rahul Verma"))
                .andExpect(jsonPath("$.email").value("rahul@example.com"))
                .andExpect(jsonPath("$.role").value("CUSTOMER"))
                .andExpect(jsonPath("$.active").value(true))
                .andExpect(jsonPath("$.passwordHash").doesNotExist());
    }

    @Test
    void registerUserShouldReturnBadRequestForInvalidPhone() throws Exception {

        mockMvc.perform(post("/api/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "fullName": "Rahul Verma",
                                "email": "rahul2@example.com",
                                "phoneNumber": "1234567890",
                                "password": "Rahul@2026"
                            }
                            """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Validation Failed"))
                .andExpect(jsonPath("$.messages.phoneNumber")
                        .value("Please provide a valid 10-digit Indian mobile number"));
    }
    @Test
    void registerUserShouldReturnConflictForDuplicateEmail() throws Exception {

        when(userService.registerUser(any(RegisterRequest.class)))
                .thenThrow(new DuplicateResourceException("Email is already registered"));

        mockMvc.perform(post("/api/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                              "fullName": "Rahul Verma",
                              "email": "rahul@example.com",
                              "phoneNumber": "9876543210",
                              "password": "Rahul@2026"
                            }
                            """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.message").value("Email is already registered"));
    }
    @Test
    void registerUserShouldReturnBadRequestForInvalidEmail() throws Exception {

        mockMvc.perform(post("/api/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                              "fullName": "Rahul Verma",
                              "email": "invalid-email",
                              "phoneNumber": "9876543210",
                              "password": "Rahul@2026"
                            }
                            """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Validation Failed"))
                .andExpect(jsonPath("$.messages.email").value("Please provide a valid email address"));
    }

    @Test
    void registerUserShouldReturnBadRequestWhenFullNameIsMissing() throws Exception {

        mockMvc.perform(post("/api/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                              "email": "rahul@example.com",
                              "phoneNumber": "9876543210",
                              "password": "Rahul@2026"
                            }
                            """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Validation Failed"))
                .andExpect(jsonPath("$.messages.fullName").value("Full name is required"));
    }


    @Test
    void registerUserShouldReturnBadRequestWhenPasswordIsMissing() throws Exception {

        mockMvc.perform(post("/api/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                              "fullName": "Rahul Verma",
                              "email": "rahul@example.com",
                              "phoneNumber": "9876543210"
                            }
                            """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Validation Failed"))
                .andExpect(jsonPath("$.messages.password").value("Password is required"));
    }

    @Test
    void registerUserShouldReturnBadRequestWhenPhoneNumberIsMissing() throws Exception {

        mockMvc.perform(post("/api/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                              "fullName": "Rahul Verma",
                              "email": "rahul@example.com",
                              "password": "Rahul@2026"
                            }
                            """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Validation Failed"))
                .andExpect(jsonPath("$.messages.phoneNumber").value("Phone number is required"));
    }
}
