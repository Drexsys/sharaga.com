package com.example.sharagaback.forum.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ReturnContentsDto<T> {

    private String message;
    private T content;

    public ReturnContentsDto(String message) {
        this.message = message;
    }

}
