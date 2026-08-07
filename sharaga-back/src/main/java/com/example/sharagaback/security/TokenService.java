package com.example.sharagaback.security;

import com.example.sharagaback.user.models.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TokenService {

    @Value("${sharaga-com.jwt.refreshExpirationMs}")
    private Long refreshTokenDurationMs;

    private final AuthenticationManager authenticationManager;
    private final JwtCore jwtCore;
    private final RefreshTokenRepository refreshTokenRepository;

    public String generateAccessToken(String username, String password) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return jwtCore.generateToken(authentication);
    }

    public String generateRefreshToken(User user) {
        String tokenHash = UUID.randomUUID().toString();

        RefreshToken token = new RefreshToken(tokenHash, user, Instant.now().plusMillis(refreshTokenDurationMs));
        refreshTokenRepository.save(token);

        return tokenHash;
    }

    public String refreshAccessToken(String tokenHash) {
        RefreshToken token = refreshTokenRepository.findByToken(tokenHash)
                .orElseThrow(() -> new IllegalArgumentException("Token not found"));

        if (!token.getExpiryDate().isBefore(Instant.now()))
            return jwtCore.generateTokenFromUsername(token.getUser().getUsername());

        refreshTokenRepository.delete(token);
        throw new IllegalArgumentException("Token is expired");
    }

    public void deleteRefreshToken(String tokenHash) {
        RefreshToken token = refreshTokenRepository.findByToken(tokenHash)
                .orElseThrow(() -> new IllegalArgumentException("Token not found"));

        refreshTokenRepository.delete(token);
    }

    public void deleteRefTokByUser(User user) {
        refreshTokenRepository.deleteAllByUser(user);
    }

}
