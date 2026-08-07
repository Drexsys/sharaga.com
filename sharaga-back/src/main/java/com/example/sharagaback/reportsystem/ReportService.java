package com.example.sharagaback.reportsystem;

import com.example.sharagaback.forum.dtos.ReturnContentsDto;
import com.example.sharagaback.forum.models.Content;
import com.example.sharagaback.forum.services.ContentService;
import com.example.sharagaback.reportsystem.dtos.ReportCreateDto;
import com.example.sharagaback.reportsystem.dtos.ReportDto;
import com.example.sharagaback.reportsystem.dtos.ResolveReportDto;
import com.example.sharagaback.reportsystem.enums.ReportTag;
import com.example.sharagaback.reportsystem.enums.ResolveReportTag;
import com.example.sharagaback.user.models.User;
import com.example.sharagaback.user.services.AuthService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Map;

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

    public ReturnContentsDto<Page<ReportDto>> getReports(Integer page, Integer pageSize) {
        contentService.validatePage(page, pageSize);

        Page<Report> reports = reportRepository.findAll(PageRequest.of(page, pageSize));

        return new ReturnContentsDto<>("Reports retrieved successfully",
                reports.map(report -> new ReportDto(
                        report.getId(),
                        report.getReason(),
                        report.getTextReason(),
                        report.getCreatedAt(),
                        report.getContent().getId(),
                        Map.of("id", report.getAuthor().getUserId().toString(),
                                "username", report.getAuthor().getUsername())
                )));
    }

    public ReturnContentsDto<ReportDto> getReport(Long id) {
        Report report = reportRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Report not found"));

        return new ReturnContentsDto<>("Report retrieved successfully",
                new ReportDto(
                        report.getId(),
                        report.getReason(),
                        report.getTextReason(),
                        report.getCreatedAt(),
                        report.getContent().getId(),
                        Map.of("id", report.getAuthor().getUserId().toString(),
                                "username", report.getAuthor().getUsername())
                )
        );
    }

    @Transactional
    public void resolveReport(ResolveReportDto body) {
        User user = authService.getAuthenticatedUser();
        if (!user.isAdmin())
            throw new IllegalArgumentException("Only admins can resolve reports");

        Report report = reportRepository.findById(body.getReportId()).orElseThrow(
                () -> new IllegalArgumentException("Report not found"));

        switch (ResolveReportTag.values()[body.getSolution()]) {
            case DELETE -> {
                deleteAllReportsForContent(report.getContent());
            } case DELETE_AND_TEMPORARY_BAN -> {
                deleteAllReportsForContent(report.getContent());
                authService.banUser(report.getContent().getUser().getUserId(),
                        body.getBanTimeHours() != null ? body.getBanTimeHours() * 3600L : 86400); // 24 hours
            } case DELETE_AND_PERMANENT_BAN -> {
                deleteAllReportsForContent(report.getContent());
                authService.banUser(report.getContent().getUser().getUserId(), 3153600000L); // 100 years
            }
        }

        if (reportRepository.existsById(body.getReportId())) {
            reportRepository.deleteById(body.getReportId());
        }
    }

    private void deleteAllReportsForContent(Content content) {
        reportRepository.deleteAllByContent(content);
        contentService.deleteContent(content.getId());
    }

}
