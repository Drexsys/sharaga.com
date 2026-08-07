package com.example.sharagaback.reportsystem;

import com.example.sharagaback.reportsystem.dtos.ReportCreateDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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
    public void getReports() {

    }

//    @GetMapping
//    public void getReport() {
//
//    }

}
