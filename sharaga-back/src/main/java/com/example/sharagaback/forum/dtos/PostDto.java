package com.example.sharagaback.forum.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.Map;

@Getter
@Schema(description = "Post payload")
public class PostDto extends CommentDto {

    @Schema(example = "Getting started")
    private final String title;

    public PostDto(Long id,
                   String title, String content,
                   Instant createdAt, Map<String, String> authorInfo) {

        super(id, content, createdAt, authorInfo);
        this.title = title;
    }

}
