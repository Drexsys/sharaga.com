package com.example.sharagaback.user;

import com.example.sharagaback.security.JwtCore;
import com.example.sharagaback.user.dto.UserLoginDto;
import com.example.sharagaback.user.dto.UserRegistrationDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtCore jwtCore;

    @PostMapping("/auth/register")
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

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(body.getUsername(), body.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtCore.generateToken(authentication);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "You registered successfully",
                        "token", jwt));
    }

    @PostMapping("/auth/login")
    public ResponseEntity<Map<String, String>> loginUser(@RequestBody UserLoginDto body) {

        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(body.getUsername(), body.getPassword())
            );
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Wrong username or password"));
        }

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtCore.generateToken(authentication);

        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("message", "You logined successfully",
                        "token", jwt));
    }

    @GetMapping
    public Iterable<User> getUsers() {
        return userRepository.findAll();
    }

    private String checkPasswords(String password1, String password2) {
        if (!Objects.equals(password1, password2))
            return "Passwords don`t equals";

        return null;
    }

}
