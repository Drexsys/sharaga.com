package com.example.sharagaback.reportsystem;

import com.example.sharagaback.forum.models.Content;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepository extends JpaRepository<Report, Long> {
    Long countReportByContent(Content content);
    void deleteAllByContent(Content content);
}
