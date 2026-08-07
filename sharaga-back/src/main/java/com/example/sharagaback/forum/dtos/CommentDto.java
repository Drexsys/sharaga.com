package com.example.sharagaback.forum.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;
import java.util.Map;

@Data
@AllArgsConstructor
public class CommentDto {

    protected Long id;
    protected String content;
    protected Instant createdAt;
    protected Map<String, String> authorInfo;
    protected Double score;
    protected Long reportCount;

}
