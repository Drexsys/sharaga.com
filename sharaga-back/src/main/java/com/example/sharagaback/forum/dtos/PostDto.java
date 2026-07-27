package com.example.sharagaback.forum.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import java.time.Instant;
import java.util.Map;

@Getter
public class PostDto extends CommentDto {

    private final String title;

    public PostDto(Long id,
                   String title, String content,
                   Instant createdAt, Map<String, String> authorInfo) {

        super(id, content, createdAt, authorInfo);
        this.title = title;
    }

}
