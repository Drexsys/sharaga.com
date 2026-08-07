package com.example.sharagaback.ratingsystem.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="avg_scores")
@Getter
@Setter
public class AvgScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double average;

    @Column(nullable = false)
    private Long count;

    @Column(nullable = false)
    private Integer maxScore;

    @OneToMany(mappedBy = "avgScore", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private List<Mark> marks = new ArrayList<>();

    public AvgScore() {}

    public AvgScore(Double average, Long count, Integer maxScore) {
        this.average = average;
        this.count = count;
        this.maxScore = maxScore;
    }

}
