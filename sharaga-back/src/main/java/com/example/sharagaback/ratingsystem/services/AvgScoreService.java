package com.example.sharagaback.ratingsystem.services;

import com.example.sharagaback.ratingsystem.models.AvgScore;
import com.example.sharagaback.ratingsystem.repositories.AvgScoreRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AvgScoreService {

    private final AvgScoreRepository avgScoreRepository;

    public AvgScore findById(Long id) {
        return avgScoreRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("AvgScore not found")
        );
    }

    public void addNewMark(Integer markVal, AvgScore avgScore) {
        long count = avgScore.getCount();

        float newAvgMark = (avgScore.getAverage() * count + markVal) / (count + 1);
        avgScore.setAverage(newAvgMark);

        avgScoreRepository.save(avgScore);
    }

    public void updateMark(Integer newMark, Integer oldMark, AvgScore avgScore) {
        long count = avgScore.getCount();

        float newAvgMark = (avgScore.getAverage() * count - oldMark + newMark) / count;
        avgScore.setAverage(newAvgMark);

        avgScoreRepository.save(avgScore);
    }

}
