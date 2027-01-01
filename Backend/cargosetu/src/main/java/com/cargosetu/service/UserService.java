
package com.cargosetu.service;

import com.cargosetu.entity.User;
import com.cargosetu.dto.RegisterRequest;
import com.cargosetu.dto.UserResponse;
import com.cargosetu.dto.UpdateProfileRequest;
import com.cargosetu.dto.ChangePasswordRequest;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User registerUser(RegisterRequest request);

    List<User> getAllUsers();

    Optional<User> getUserById(Long id);

    Optional<User> getUserByEmail(String email);
    UserResponse getCurrentUser();

    UserResponse updateProfile(
            Long userId,
            UpdateProfileRequest request
    );
    void changePassword(ChangePasswordRequest request);
}
