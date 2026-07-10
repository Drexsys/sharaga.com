package com.example.sharagaback.user;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    @PostMapping
    public ResponseEntity<String> registerUser(@Valid @RequestBody UserRegistrationDto body) {

        if (userRepository.existsByUsernameOrEmail(body.getUsername(), body.getEmail()))
            return ResponseEntity.ok("Username and email must be uniq");

        userRepository.save(new User(body.getUsername(), body.getEmail(), body.getPasswordHash()));
        return ResponseEntity.ok("");
    }

}
