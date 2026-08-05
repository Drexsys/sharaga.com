package com.example.sharagaback.security;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
public class RefAcsTokenDto {

    @Schema(example = "refresh-token-value")
    @NotBlank(message = "refresh token is required")
    private String refreshToken;

}
