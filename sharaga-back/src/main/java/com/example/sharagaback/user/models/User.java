package com.example.sharagaback.user.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.Instant;

@Entity
@Table(name="users")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long userId;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    @Column(nullable = false)
    private final Instant createdAt;

    private boolean isBaned;

    @Column(nullable = false)
    private boolean isAdmin;

    public User() {
        this.createdAt = Instant.now();
    }

    public User(String username, String email, String passwordHash) {
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;

        this.createdAt = Instant.now();
        this.isBaned = false;
        this.isAdmin = false;
    }

}
