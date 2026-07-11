package com.example.sharagaback.user;

import com.example.sharagaback.user.dto.UserLoginDto;
import com.example.sharagaback.user.dto.UserRegistrationDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> registerUser(@Valid @RequestBody UserRegistrationDto body) {

        if (userRepository.existsByUsernameOrEmail(body.getUsername(), body.getEmail()))
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Username and email must be uniq"));

        String validPass = checkPasswords(body.getPassword(), body.getConfirmPass());
        if (validPass != null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", validPass));

        String hashedPwd = passwordEncoder.encode(body.getPassword());

        userRepository.save(new User(body.getUsername(), body.getEmail(), hashedPwd));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "You registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> loginUser(@RequestBody UserLoginDto body) {

        var user = userRepository.findUserByUsername(body.getUsername());

        if (user.isEmpty() || !passwordEncoder.matches(body.getPassword(), user.get().getPasswordHash()))
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Wrong username or password"));

        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("message", "You logined successfully"));
    }

    private String checkPasswords(String password1, String password2) {
        if (!Objects.equals(password1, password2))
            return "Passwords don`t equals";

        return null;
    }

}
