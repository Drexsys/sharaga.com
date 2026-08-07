package com.example.sharagaback.reportsystem.dtos;

import com.example.sharagaback.reportsystem.enums.ReportTag;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;
import java.util.Map;

@Data
@AllArgsConstructor
public class ReportDto {

    private Long id;
    private ReportTag reason;
    private String description;
    private Instant createdAt;
    private Long targetId;
    private Map<String, String> authorInfo;

}
