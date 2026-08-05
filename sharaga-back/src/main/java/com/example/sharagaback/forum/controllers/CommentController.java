package com.example.sharagaback.forum.controllers;

import com.example.sharagaback.forum.dtos.CommentCreateDto;
import com.example.sharagaback.forum.dtos.CommentDto;
import com.example.sharagaback.forum.dtos.ReturnContentsDto;
import com.example.sharagaback.forum.services.CommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
@Tag(name = "Comments", description = "Forum comment endpoints")
public class CommentController {

    private final CommentService commentService;

    @PostMapping
    @Operation(summary = "Create a comment")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Comment created"),
            @ApiResponse(responseCode = "400", description = "Validation or business error"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public ResponseEntity<Map<String, String>> createComment(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    description = "Comment payload",
                    content = @Content(schema = @Schema(implementation = CommentCreateDto.class))
            )
            @Valid @RequestBody CommentCreateDto body) {

        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("message", "Comment created successfully",
                            "commentId", commentService.create(body).toString()));

        } catch(IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", e.getMessage()));
        }

    }

    @GetMapping
    @Operation(summary = "List comments by parent id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Comments retrieved"),
            @ApiResponse(responseCode = "400", description = "Invalid paging parameters")
    })
    public ResponseEntity<ReturnContentsDto<Page<CommentDto>>> getComments(
            @Parameter(description = "Zero-based page index", example = "0")
            @RequestParam(defaultValue = "0") Integer page,
            @Parameter(description = "Page size", example = "10")
            @RequestParam(defaultValue = "10") Integer pageSize,
            @Parameter(description = "Parent post/comment id", example = "1")
            @RequestParam Long parentId
    ) {

        try {
            return ResponseEntity.ok(commentService.getComments(page, pageSize, parentId));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ReturnContentsDto<>(e.getMessage()));
        }
    }

}
