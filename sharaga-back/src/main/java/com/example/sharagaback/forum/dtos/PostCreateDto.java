package com.example.sharagaback.forum.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PostCreateDto {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Content is required")
    private String content;

}
