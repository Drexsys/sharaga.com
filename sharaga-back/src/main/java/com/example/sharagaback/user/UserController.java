package com.example.sharagaback.user;

import com.example.sharagaback.security.RefAcsTokenDto;
import com.example.sharagaback.security.TokenService;
import com.example.sharagaback.user.dto.UserLoginDto;
import com.example.sharagaback.user.dto.UserRegistrationDto;
import com.example.sharagaback.user.services.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(name = "Users", description = "Authentication and session endpoints")
public class UserController {

    private final AuthService authService;
    private final TokenService tokenService;

    @PostMapping("/auth/register")
    @Operation(summary = "Register a new user")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "User registered"),
            @ApiResponse(responseCode = "400", description = "Validation or business error")
    })
    public ResponseEntity<Map<String, String>> registerUser(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    description = "Registration payload",
                    content = @Content(schema = @Schema(implementation = UserRegistrationDto.class))
            )
            @Valid @RequestBody UserRegistrationDto body) {

        try {
            var tokens = authService.registerUser(body);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("message", "You registered successfully",
                            "acsToken", tokens.get("acsToken"),
                            "refToken", tokens.get("refToken")));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }

    }

    @PostMapping("/auth/login")
    @Operation(summary = "Login with username and password")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User logged in"),
            @ApiResponse(responseCode = "401", description = "Wrong username or password")
    })
    public ResponseEntity<Map<String, String>> loginUser(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    description = "Login payload",
                    content = @Content(schema = @Schema(implementation = UserLoginDto.class))
            )
            @RequestBody UserLoginDto body) {

        try {
            var tokens = authService.loginUser(body);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(Map.of("message", "You logined successfully",
                            "acsToken", tokens.get("acsToken"),
                            "refToken", tokens.get("refToken")));

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Wrong username or password"));
        }

    }

    @PostMapping("/auth/refresh")
    @Operation(summary = "Refresh access token using refresh token")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Token refreshed"),
            @ApiResponse(responseCode = "401", description = "Invalid refresh token")
    })
    public ResponseEntity<Map<String, String>> refreshAccessToken(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    description = "Refresh token payload",
                    content = @Content(schema = @Schema(implementation = RefAcsTokenDto.class))
            )
            @Valid @RequestBody RefAcsTokenDto body) {

        try {
            String jwt = tokenService.refreshAccessToken(body.getRefreshToken());
            return ResponseEntity.status(HttpStatus.OK)
                    .body(Map.of("message", "Token refreshed successfully",
                            "token", jwt));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", e.getMessage()));
        }

    }

    @DeleteMapping("/logout")
    @Operation(summary = "Logout and revoke refresh token")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User logged out"),
            @ApiResponse(responseCode = "401", description = "Invalid refresh token or unauthorized")
    })
    public ResponseEntity<Map<String, String>> logoutUser(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    description = "Refresh token payload",
                    content = @Content(schema = @Schema(implementation = RefAcsTokenDto.class))
            )
            @Valid @RequestBody RefAcsTokenDto body) {

        try {
            tokenService.deleteRefreshToken(body.getRefreshToken());
            return ResponseEntity.status(HttpStatus.OK)
                    .body(Map.of("message", "You logged out successfully"));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", e.getMessage()));
        }

    }

}
