package com.example.sharagaback.forum.controllers;

import com.example.sharagaback.forum.dtos.CommentCreateDto;
import com.example.sharagaback.forum.dtos.CommentDto;
import com.example.sharagaback.forum.dtos.ReturnContentsDto;
import com.example.sharagaback.forum.services.CommentService;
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
public class CommentController {

    private final CommentService commentService;

    @PostMapping
    public ResponseEntity<Map<String, String>> createComment(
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
    public ResponseEntity<ReturnContentsDto<Page<CommentDto>>> getComments(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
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
