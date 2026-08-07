package com.example.sharagaback.ratingsystem.repositories;

import com.example.sharagaback.ratingsystem.models.AvgScore;
import com.example.sharagaback.ratingsystem.models.Mark;
import com.example.sharagaback.user.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MarkRepository extends JpaRepository<Mark, Long> {
    Optional<Mark> findMarkByAvgScoreAndUser(AvgScore avgScore, User user);
}
