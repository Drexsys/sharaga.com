package com.example.sharagaback.forum.models;

import com.example.sharagaback.ratingsystem.models.AvgScore;
import com.example.sharagaback.user.models.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@NoArgsConstructor
public abstract class Content {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String content;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @ManyToOne
    @JoinColumn(name = "user_id",
            referencedColumnName = "userId",
            updatable = false,
            nullable = false)
    private User user;

    @OneToOne(cascade = CascadeType.REMOVE)
    @JoinColumn(name = "avg_score_id", nullable = false)
    private AvgScore avgScore;

    protected Content(User user, AvgScore avgScore) {
        this.createdAt = Instant.now();
        this.user = user;
        this.avgScore = avgScore;
    }

}
