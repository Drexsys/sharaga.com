package com.example.sharagaback.forum.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ReturnContentsDto<T> {

    private String message;
    private List<T> contents;

    public ReturnContentsDto(String message) {
        this.message = message;
    }

}
