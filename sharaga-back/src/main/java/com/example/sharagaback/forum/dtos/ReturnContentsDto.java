package com.example.sharagaback.forum.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.domain.Page;

import java.util.List;

@Data
@AllArgsConstructor
public class ReturnContentsDto<T> {

    private String message;
    private Page<T> contents;

    public ReturnContentsDto(String message) {
        this.message = message;
    }

}
