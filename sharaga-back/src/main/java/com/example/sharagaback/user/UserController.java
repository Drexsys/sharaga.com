package com.example.sharagaback.user;

import com.example.sharagaback.user.dto.UserLoginDto;
import com.example.sharagaback.user.dto.UserRegistrationDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> registerUser(@Valid @RequestBody UserRegistrationDto body) {

        if (userRepository.existsByUsernameOrEmail(body.getUsername(), body.getEmail()))
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Username and email must be uniq"));

        userRepository.save(new User(body.getUsername(), body.getEmail(), body.getPasswordHash()));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "You registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> loginUser(@RequestBody UserLoginDto body) {

        User user = userRepository.findUserByUsernameAndPasswordHash(
                body.getUsername(),
                body.getPasswordHash()
        );

        if (user == null)
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Wrong username and password"));

        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("message", "You logined successfully"));
    }

}
