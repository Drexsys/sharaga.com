package com.example.sharagaback.forum.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
public class CommentCreateDto {

    @Schema(example = "Nice post!")
    @NotBlank(message = "Content is required")
    private String content;

    @Schema(example = "1")
    @NotNull(message = "Parent ID is required")
    private Long parentId;

}
