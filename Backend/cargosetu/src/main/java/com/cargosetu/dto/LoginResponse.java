
package com.cargosetu.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponse {

    private String accessToken;

    private String tokenType = "Bearer";

    private long expiresIn;

    private UserResponse user;
}
