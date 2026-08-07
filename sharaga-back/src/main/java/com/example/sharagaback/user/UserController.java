package com.example.sharagaback.user;

import com.example.sharagaback.security.RefAcsTokenDto;
import com.example.sharagaback.security.TokenService;
import com.example.sharagaback.user.dto.UserLoginDto;
import com.example.sharagaback.user.dto.UserRegistrationDto;
import com.example.sharagaback.user.services.AuthService;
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
public class UserController {

    private final AuthService authService;
    private final TokenService tokenService;

    @PostMapping("/auth/register")
    public ResponseEntity<Map<String, String>> registerUser(@Valid @RequestBody UserRegistrationDto body) {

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
    public ResponseEntity<Map<String, String>> loginUser(@RequestBody UserLoginDto body) {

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
    public ResponseEntity<Map<String, String>> refreshAccessToken(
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
    public ResponseEntity<Map<String, String>> logoutUser(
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
