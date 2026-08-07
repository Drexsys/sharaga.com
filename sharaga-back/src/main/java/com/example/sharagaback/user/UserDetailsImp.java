package com.example.sharagaback.user;

import com.example.sharagaback.user.models.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@AllArgsConstructor
public class UserDetailsImp implements UserDetails {

    private Long userId;
    private String username;
    private String email;

    @JsonIgnore
    private String password;

    public static UserDetailsImp build(User user) {
        return new UserDetailsImp(
                user.getUserId(),
                user.getUsername(),
                user.getEmail(),
                user.getPasswordHash()
        );
    }

    @Override
    @NonNull
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public @Nullable String getPassword() {
        return password;
    }

    @Override
    @NonNull
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // Акаунт не протермінований
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // Акаунт не заблокований
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // Пароль не протермінований
    }

    @Override
    public boolean isEnabled() {
        return true; // Акаунт активний
    }
}