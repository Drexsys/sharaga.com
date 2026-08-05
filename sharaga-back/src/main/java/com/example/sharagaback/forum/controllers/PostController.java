package com.example.sharagaback.forum.controllers;

import com.example.sharagaback.forum.dtos.PostCreateDto;
import com.example.sharagaback.forum.dtos.PostDto;
import com.example.sharagaback.forum.dtos.ReturnContentsDto;
import com.example.sharagaback.forum.services.PostService;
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
@RequestMapping("/posts")
@RequiredArgsConstructor
@Tag(name = "Posts", description = "Forum post endpoints")
public class PostController {

    private final PostService postService;

    @PostMapping
    @Operation(summary = "Create a post")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Post created"),
            @ApiResponse(responseCode = "400", description = "Validation or business error"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public ResponseEntity<Map<String, String>> create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    description = "Post payload",
                    content = @Content(schema = @Schema(implementation = PostCreateDto.class))
            )
            @Valid @RequestBody PostCreateDto body) {

        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("message", "Post created successfully",
                            "postId", postService.create(body).toString()));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    @Operation(summary = "List posts")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Posts retrieved"),
            @ApiResponse(responseCode = "400", description = "Invalid paging parameters")
    })
    public ResponseEntity<ReturnContentsDto<Page<PostDto>>> getPosts(
            @Parameter(description = "Zero-based page index", example = "0")
            @RequestParam(defaultValue = "0") Integer page,
            @Parameter(description = "Page size", example = "10")
            @RequestParam(defaultValue = "10") Integer pageSize
    ) {
        try {
            return ResponseEntity.ok(postService.getPosts(page, pageSize));

        } catch(IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ReturnContentsDto<>(e.getMessage()));
        }

    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a post by id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Post retrieved"),
            @ApiResponse(responseCode = "400", description = "Post not found or invalid id")
    })
    public ResponseEntity<ReturnContentsDto<PostDto>> getPost(
            @Parameter(description = "Post id", example = "1")
            @PathVariable Long id
    ) {

        try {
            return ResponseEntity.ok(postService.getPost(id));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ReturnContentsDto<>(e.getMessage()));
        }

    }

}
