package com.example.sharagaback.forum.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ReturnPostsDto {

    private String message;
    private List<PostDto> posts;

    public ReturnPostsDto(String message) {
        this.message = message;
    }

}
