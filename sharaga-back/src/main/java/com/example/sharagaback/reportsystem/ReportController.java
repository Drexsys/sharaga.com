package com.example.sharagaback.reportsystem;

import com.example.sharagaback.forum.dtos.ReturnContentsDto;
import com.example.sharagaback.reportsystem.dtos.ReportCreateDto;
import com.example.sharagaback.reportsystem.dtos.ReportDto;
import com.example.sharagaback.reportsystem.dtos.ResolveReportDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/report")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @PostMapping
    public ResponseEntity<Map<String, String>> createReport(@Valid @RequestBody ReportCreateDto body) {

        try {
            reportService.createReport(body);
            return ResponseEntity.status(201)
                    .body(Map.of("message", "Report created successfully"));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400)
                    .body(Map.of("error", e.getMessage()));

        } catch (RuntimeException e) {
            return ResponseEntity.status(401)
                    .body(Map.of("error", e.getMessage()));
        }

    }

    @GetMapping
    public ResponseEntity<ReturnContentsDto<Page<ReportDto>>> getReports(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize
    ) {

        try {
            ReturnContentsDto<Page<ReportDto>> reports = reportService.getReports(page, pageSize);
            return ResponseEntity.status(200)
                    .body(reports);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400)
                    .body(new ReturnContentsDto<>(e.getMessage()));
        }

    }

    @GetMapping("/{id}")
    public ResponseEntity<ReturnContentsDto<ReportDto>> getReport(@PathVariable Long id) {

        try {
            ReturnContentsDto<ReportDto> report = reportService.getReport(id);
            return ResponseEntity.status(200)
                    .body(report);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400)
                    .body(new ReturnContentsDto<>(e.getMessage()));
        }

    }

    @DeleteMapping
    public ResponseEntity<Map<String, String>> resolveReport(@Valid @RequestBody ResolveReportDto body) {

        try {
            reportService.resolveReport(body);
            return ResponseEntity.status(200)
                    .body(Map.of("message", "Report resolved successfully"));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400)
                    .body(Map.of("error", e.getMessage()));

        } catch (RuntimeException e) {
            return ResponseEntity.status(401)
                    .body(Map.of("error", e.getMessage()));
        }

    }

}
