package com.example.sharagaback.user.services;

import com.example.sharagaback.security.TokenService;
import com.example.sharagaback.user.models.User;
import com.example.sharagaback.user.repositories.UserConfigRepository;
import com.example.sharagaback.user.repositories.UserRepository;
import com.example.sharagaback.user.dto.UserLoginDto;
import com.example.sharagaback.user.dto.UserRegistrationDto;
import com.example.sharagaback.user.models.UserConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final UserConfigRepository userConfigRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public Map<String, String> registerUser(UserRegistrationDto body) {
        if (userRepository.existsByUsernameOrEmail(body.getUsername(), body.getEmail()))
            throw new IllegalArgumentException("Username and email must be unique");

        checkPasswords(body.getPassword(), body.getConfirmPass());

        String hashedPwd = passwordEncoder.encode(body.getPassword());
        User user = new User(body.getUsername(), body.getEmail(), hashedPwd);
        userRepository.save(user);

        UserConfig userConfig = new UserConfig(user);
        userConfigRepository.save(userConfig);

        String acsToken = tokenService.generateAccessToken(body.getUsername(), body.getPassword());
        String refToken = tokenService.generateRefreshToken(user);

        return Map.of("acsToken", acsToken,
                "refToken", refToken);
    }

    public Map<String, String> loginUser(UserLoginDto body) {
        String acsToken = tokenService.generateAccessToken(body.getUsername(), body.getPassword());

        User user = userRepository.findUserByUsername(body.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        checkIsBanned(user);

        String refToken = tokenService.generateRefreshToken(user);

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

    public void banUser(Long id, Long timeSec) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setBaned(true);
        userRepository.save(user);
        tokenService.deleteRefTokByUser(user);

        Instant banExpiration = Instant.now().plusSeconds(timeSec);

        UserConfig userConfig = userConfigRepository.findUserConfigByUser(user)
                .orElseThrow(() -> new RuntimeException("User config not found"));
        userConfig.setBanExpiration(banExpiration);
        userConfigRepository.save(userConfig);
    }

    private void checkPasswords(String password1, String password2) {
        if (!Objects.equals(password1, password2))
            throw new IllegalArgumentException("Passwords don`t equals");
    }

    private void checkIsBanned(User user) {
        if (user.isBaned()) {
            UserConfig userConfig = userConfigRepository.findUserConfigByUser(user)
                    .orElseThrow(() -> new RuntimeException("UserConfig not found"));

            if (userConfig.getBanExpiration() != null && Instant.now().isAfter(userConfig.getBanExpiration())) {
                user.setBaned(false);
                userConfig.setBanExpiration(null);
                userConfig.setBanReason(null);

                userRepository.save(user);
                userConfigRepository.save(userConfig);

            } else {
                throw new RuntimeException("User is banned");
            }
        }

    }

}
