package com.example.sharagaback.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
public class UserRegistrationDto extends UserLoginDto {

    @Schema(example = "john_doe@tntu.edu.ua")
    @NotBlank(message = "Email must be provided")
    @Pattern(
            regexp = "^[^@]+@(tntu\\.edu\\.ua)$",
            message = "Domain must be only tntu.edu.ua"
    )
    private String email;

    @Schema(example = "StrongPass123")
    @NotBlank(message = "Confirm password must be provided")
    @Size(min = 8, max = 20,
            message = "Password must be greater than 8 and less than 20")
    @Pattern(regexp = "^\\S+$", message = "Password have not to contain space or tab")
    private String confirmPass;

}
