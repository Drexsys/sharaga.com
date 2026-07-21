package com.example.sharagaback.forum.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;
import java.util.Map;

@Data
@AllArgsConstructor
public class PostDto {

    private Long id;
    private String title;
    private String content;
    private Instant createdAt;
    private Map<String, String> authorInfo;

}
