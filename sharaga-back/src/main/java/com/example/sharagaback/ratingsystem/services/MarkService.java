package com.example.sharagaback.ratingsystem.services;

import com.example.sharagaback.ratingsystem.models.AvgScore;
import com.example.sharagaback.ratingsystem.models.Mark;
import com.example.sharagaback.ratingsystem.repositories.MarkRepository;
import com.example.sharagaback.user.models.User;
import com.example.sharagaback.user.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MarkService {

    private final MarkRepository markRepository;
    private final AvgScoreService avgScoreService;
    private final AuthService authService;

    public void addMark(Map<String, String> body) {
        Long itemId = Long.parseLong(body.get("itemId"));
        int markValue = Integer.parseInt(body.get("markValue"));

        User user = authService.getAuthenticatedUser();
        AvgScore avgScore = avgScoreService.findById(itemId);

        if (markValue < 0 || markValue > avgScore.getMaxScore())
            throw new IllegalArgumentException("Mark value must be between 0 and " + avgScore.getMaxScore());

        Optional<Mark> markOp = markRepository.findMarkByAvgScoreAndUser(avgScore, user);
        if (markOp.isPresent()) {
            updateMark(markOp.get(), markValue);
            return;
        }

        markRepository.save(new Mark(user, avgScore, markValue));
        avgScoreService.addNewMark(markValue, avgScore);
    }

    private void updateMark(Mark mark, Integer markValue) {
        avgScoreService.updateMark(markValue, mark.getMark(), mark.getAvgScore());
        mark.setMark(markValue);
        markRepository.save(mark);
    }

}
