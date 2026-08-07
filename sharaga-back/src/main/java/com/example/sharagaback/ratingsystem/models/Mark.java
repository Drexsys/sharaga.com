package com.example.sharagaback.ratingsystem.models;

import com.example.sharagaback.user.models.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="marks")
@Getter
@Setter
public class Mark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "avg_score_id")
    private AvgScore avgScore;

    @Column(nullable = false)
    private Integer mark;

    public Mark() {}

    public Mark(User user, AvgScore avgScore, Integer mark) {
        this.user = user;
        this.avgScore = avgScore;
        this.mark = mark;
    }

}
