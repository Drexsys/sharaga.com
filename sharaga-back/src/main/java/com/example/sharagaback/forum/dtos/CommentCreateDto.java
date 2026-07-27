package com.example.sharagaback.forum.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CommentCreateDto {

    @NotBlank(message = "Content is required")
    private String content;

    @NotNull(message = "Parent ID is required")
    private Long parentId;

}
