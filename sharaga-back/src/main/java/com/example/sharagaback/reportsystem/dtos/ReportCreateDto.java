package com.example.sharagaback.reportsystem.dtos;

import com.example.sharagaback.reportsystem.ReportTag;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ReportCreateDto {

    @NotNull(message = "Target ID is required")
    private Long targetId;

    @NotNull(message = "Reason is required")
    @Min(value = 0, message = "Min value 0")
    @Max(value = 7, message = "Max value 7")
    private Integer reason;

    @NotBlank(message = "Description is required")
    private String description;

}
