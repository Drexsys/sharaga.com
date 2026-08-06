package com.example.sharagaback.ratingsystem.services;

import com.example.sharagaback.ratingsystem.models.AvgScore;
import com.example.sharagaback.ratingsystem.repositories.AvgScoreRepository;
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

        double newAvgMark = (avgScore.getAverage() * count + markVal) / ++count;
        avgScore.setAverage(newAvgMark);
        avgScore.setCount(count);

        avgScoreRepository.save(avgScore);
    }

    public void updateMark(Integer newMark, Integer oldMark, AvgScore avgScore) {
        long count = avgScore.getCount();

        double newAvgMark = (avgScore.getAverage() * count - oldMark + newMark) / count;
        avgScore.setAverage(newAvgMark);

        avgScoreRepository.save(avgScore);
    }

    public AvgScore create(Integer maxScore) {
        AvgScore avgScore = new AvgScore(0.0, 0L, maxScore);
        return avgScoreRepository.save(avgScore);
    }

}
