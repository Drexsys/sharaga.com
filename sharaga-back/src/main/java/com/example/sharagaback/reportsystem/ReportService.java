package com.example.sharagaback.reportsystem;

import com.example.sharagaback.forum.models.Content;
import com.example.sharagaback.forum.services.ContentService;
import com.example.sharagaback.reportsystem.dtos.ReportCreateDto;
import com.example.sharagaback.user.User;
import com.example.sharagaback.user.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final ReportRepository reportRepository;
    private final ContentService contentService;
    private final AuthService authService;

    public void createReport(ReportCreateDto body) {
        Content target = contentService.findContentById(body.getTargetId());
        User author = authService.getAuthenticatedUser();

        reportRepository.save(new Report(ReportTag.values()[body.getReason()],
                target, author, body.getDescription()));
    }

}
