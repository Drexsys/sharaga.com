package com.example.sharagaback.security;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RefAcsTokenDto {

    @NotBlank(message = "refresh token is required")
    private String refreshToken;

}
