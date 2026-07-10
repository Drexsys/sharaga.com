package com.example.sharagaback.user;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByUsernameOrEmail(String username, String email);
    User findUserByUsernameAndPasswordHash(String username, String passwordHash);
}
