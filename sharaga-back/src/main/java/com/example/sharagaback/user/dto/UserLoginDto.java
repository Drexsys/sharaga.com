package com.example.sharagaback.user.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserLoginDto {

    @NotBlank(message = "Username must obe provided")
    private String username;

    @NotBlank(message = "Password must be provided")
    private String passwordHash;

}
