package com.example.sharagaback.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class UserRegistrationDto {

    @NotBlank(message = "User must be provided")
    private String username;

    @NotBlank(message = "Email must be provided")
    @Pattern(
            regexp = "^[^@]+@(tntu\\.edu\\.ua)$",
            message = "Domain must be only tntu.edu.ua"
    )
    private String email;

    @NotBlank(message = "Password must be provided")
    private String passwordHash;

}
