package com.example.sharagaback.forum.controllers;

import com.example.sharagaback.forum.dtos.PostCreateDto;
import com.example.sharagaback.forum.dtos.PostDto;
import com.example.sharagaback.forum.dtos.ReturnContentsDto;
import com.example.sharagaback.forum.services.PostService;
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
public class PostController {

    private final PostService postService;

    @PostMapping
    public ResponseEntity<Map<String, String>> create(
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
    public ResponseEntity<ReturnContentsDto<Page<PostDto>>> getPosts(
            @RequestParam(defaultValue = "0") Integer page,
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
    public ResponseEntity<ReturnContentsDto<PostDto>> getPost(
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
