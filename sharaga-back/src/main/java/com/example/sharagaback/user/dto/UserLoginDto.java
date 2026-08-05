package com.example.sharagaback.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
public class UserLoginDto {

    @Schema(example = "john_doe")
    @NotBlank(message = "Username must obe provided")
    private String username;

    @Schema(example = "StrongPass123")
    @NotBlank(message = "Password must be provided")
    @Size(min = 8, max = 20,
            message = "Password must be greater than 8 and less than 20")
    @Pattern(regexp = "^\\S+$", message = "Password have not to contain space or tab")
    private String password;

}
