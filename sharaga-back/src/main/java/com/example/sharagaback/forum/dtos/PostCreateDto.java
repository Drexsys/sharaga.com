package com.example.sharagaback.forum.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
public class PostCreateDto {

    @Schema(example = "My first post")
    @NotBlank(message = "Title is required")
    private String title;

    @Schema(example = "This is the post content.")
    @NotBlank(message = "Content is required")
    private String content;

}
