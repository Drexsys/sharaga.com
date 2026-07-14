package com.example.sharagaback.user;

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

    @PostMapping("/auth/register")
    public ResponseEntity<Map<String, String>> registerUser(@Valid @RequestBody UserRegistrationDto body) {

        try {
            String jwt = authService.registerUser(body);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("message", "You registered successfully",
                            "token", jwt));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }

    }

    @PostMapping("/auth/login")
    public ResponseEntity<Map<String, String>> loginUser(@RequestBody UserLoginDto body) {

        try {
            String jwt = authService.loginUser(body);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(Map.of("message", "You logined successfully",
                            "token", jwt));

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Wrong username or password"));
        }

    }

}
