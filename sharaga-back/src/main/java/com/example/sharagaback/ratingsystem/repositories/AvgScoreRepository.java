package com.example.sharagaback.ratingsystem.repositories;

import com.example.sharagaback.ratingsystem.models.AvgScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AvgScoreRepository extends JpaRepository<AvgScore, Long> {
}
