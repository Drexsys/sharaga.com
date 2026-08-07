package com.example.sharagaback.reportsystem.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ResolveReportDto {

    @NotNull(message = "Resolve report tag is required")
    private Long reportId;

    @NotNull(message = "Solution is required")
    @Min(value = 0, message = "Solution must be a non-negative integer")
    @Max(value = 3, message = "Solution must be 0, 1, 2, or 3")
    private Integer solution;

    private Integer banTimeHours;

}
