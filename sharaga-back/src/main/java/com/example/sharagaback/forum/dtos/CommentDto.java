package com.example.sharagaback.forum.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.Map;

@Data
@AllArgsConstructor
@Schema(description = "Comment payload")
public class CommentDto {

    @Schema(example = "10")
    protected Long id;
    @Schema(example = "Nice post!")
    protected String content;
    @Schema(example = "2026-08-05T08:23:48Z")
    protected Instant createdAt;
    @Schema(description = "Author metadata")
    protected Map<String, String> authorInfo;

}
