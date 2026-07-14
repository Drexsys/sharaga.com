package com.example.sharagaback.user.services;

import com.example.sharagaback.security.JwtCore;
import com.example.sharagaback.user.User;
import com.example.sharagaback.user.UserRepository;
import com.example.sharagaback.user.dto.UserLoginDto;
import com.example.sharagaback.user.dto.UserRegistrationDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtCore jwtCore;

    public String registerUser(UserRegistrationDto body) {
        if (userRepository.existsByUsernameOrEmail(body.getUsername(), body.getEmail()))
            throw new IllegalArgumentException("Username and email must be unique");

        checkPasswords(body.getPassword(), body.getConfirmPass());

        String hashedPwd = passwordEncoder.encode(body.getPassword());
        userRepository.save(new User(body.getUsername(), body.getEmail(), hashedPwd));

        return generateToken(body.getUsername(), body.getPassword());
    }

    public String loginUser(UserLoginDto body) {
        return generateToken(body.getUsername(), body.getPassword());
    }

    private void checkPasswords(String password1, String password2) {
        if (!Objects.equals(password1, password2))
            throw new IllegalArgumentException("Passwords don`t equals");
    }

    private String generateToken(String username, String password) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return jwtCore.generateToken(authentication);
    }

}
