package com.example.sharagaback.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserLoginDto {

    @NotBlank(message = "Username must obe provided")
    private String username;

    @NotBlank(message = "Password must be provided")
    @Size(min = 8, max = 20,
            message = "Password must be greater than 8 and less than 20")
    @Pattern(regexp = "^\\S+$", message = "Password have not to contain space or tab")
    private String password;

}
