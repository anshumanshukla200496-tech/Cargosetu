
package com.cargosetu.service;

import com.cargosetu.dto.LoginRequest;
import com.cargosetu.dto.LoginResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);
}
