package com.example.sharagaback.user.services;

import com.example.sharagaback.security.TokenService;
import com.example.sharagaback.user.User;
import com.example.sharagaback.user.UserRepository;
import com.example.sharagaback.user.dto.UserLoginDto;
import com.example.sharagaback.user.dto.UserRegistrationDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public Map<String, String> registerUser(UserRegistrationDto body) {
        if (userRepository.existsByUsernameOrEmail(body.getUsername(), body.getEmail()))
            throw new IllegalArgumentException("Username and email must be unique");

        checkPasswords(body.getPassword(), body.getConfirmPass());

        String hashedPwd = passwordEncoder.encode(body.getPassword());
        User user = new User(body.getUsername(), body.getEmail(), hashedPwd);
        userRepository.save(user);

        String acsToken = tokenService.generateAccessToken(body.getUsername(), body.getPassword());
        String refToken = tokenService.generateRefreshToken(user);

        return Map.of("acsToken", acsToken,
                "refToken", refToken);
    }

    public Map<String, String> loginUser(UserLoginDto body) {
        String acsToken = tokenService.generateAccessToken(body.getUsername(), body.getPassword());
        String refToken = tokenService.
                generateRefreshToken(userRepository.findUserByUsername(body.getUsername()).orElseThrow());

        return Map.of("acsToken", acsToken, "refToken", refToken);
    }

    public User getAuthenticatedUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null)
            throw new RuntimeException("User is not authenticated");

        String username = auth.getName();
        return userRepository.findUserByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    private void checkPasswords(String password1, String password2) {
        if (!Objects.equals(password1, password2))
            throw new IllegalArgumentException("Passwords don`t equals");
    }

}
