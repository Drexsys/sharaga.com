package com.example.sharagaback.user.repositories;

import com.example.sharagaback.user.models.User;
import com.example.sharagaback.user.models.UserConfig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserConfigRepository extends JpaRepository<UserConfig, Long> {
    Optional<UserConfig> findUserConfigByUser(User user);
}
