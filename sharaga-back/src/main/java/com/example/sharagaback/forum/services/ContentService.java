package com.example.sharagaback.forum.services;

import com.example.sharagaback.forum.models.Content;
import com.example.sharagaback.forum.repositories.ContentRepository;
import com.example.sharagaback.ratingsystem.models.AvgScore;
import com.example.sharagaback.ratingsystem.services.AvgScoreService;
import com.example.sharagaback.reportsystem.ReportRepository;
import com.example.sharagaback.reportsystem.ReportService;
import com.example.sharagaback.user.User;
import com.example.sharagaback.user.UserRepository;
import com.example.sharagaback.user.services.AuthService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ContentService {

    protected final AuthService authService;
    protected final ContentRepository contentRepository;
    protected final AvgScoreService avgScoreService;
    protected final ReportRepository reportRepository;

    public void validatePage(Integer page, Integer pageSize) {
        if (page < 0 || pageSize < 1)
            throw new IllegalArgumentException("page must be greater than to -1 and pageSize must be greater than 0");
        if (pageSize > 20)
            throw new IllegalArgumentException("pageSize must be less than 21");
    }

    protected User getAuthenticatedUser() {
        return authService.getAuthenticatedUser();
    }

    protected AvgScore createAvgScore() {
        return avgScoreService.create(5);
    }

    public Content findContentById(Long id) {
        return contentRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Content not found"));
    }

    public void deleteContent(Long id) {
        if (!contentRepository.existsById(id))
            throw new IllegalArgumentException("Content not found");
        contentRepository.deleteById(id);
    }

}
