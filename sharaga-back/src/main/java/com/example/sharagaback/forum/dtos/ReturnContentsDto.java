package com.example.sharagaback.forum.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@AllArgsConstructor
@Schema(description = "Generic response wrapper")
public class ReturnContentsDto<T> {

    @Schema(example = "posts retrieved successfully")
    private String message;
    private T content;

    public ReturnContentsDto(String message) {
        this.message = message;
    }

}
