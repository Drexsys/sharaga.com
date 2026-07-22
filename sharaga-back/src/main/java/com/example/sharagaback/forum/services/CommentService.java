package com.example.sharagaback.forum.services;

import com.example.sharagaback.forum.dtos.CommentCreateDto;
import com.example.sharagaback.forum.dtos.CommentDto;
import com.example.sharagaback.forum.dtos.ReturnContentsDto;
import com.example.sharagaback.forum.models.Comment;
import com.example.sharagaback.forum.models.Content;
import com.example.sharagaback.forum.repositories.CommentRepository;
import com.example.sharagaback.forum.repositories.ContentRepository;
import com.example.sharagaback.user.User;
import com.example.sharagaback.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final ContentRepository contentRepository;

    public void create(CommentCreateDto body) {
        Content parent = contentRepository.findById(body.getParentId()).orElseThrow(
                () -> new IllegalArgumentException("Parent content not found"));

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null)
            throw new RuntimeException("User is not authenticated");

        String username = auth.getName();
        User user = userRepository.findUserByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        commentRepository.save(new Comment(user, body.getContent(), parent));
    }

    public ReturnContentsDto<CommentDto> getComments(Integer page, Integer pageSize, Long parentId) {
        if (page < 0 || pageSize < 1)
            throw new IllegalArgumentException("page must be greater than to -1 and pageSize must be greater than 0");
        if (pageSize > 20)
            throw new IllegalArgumentException("pageSize must be less than 21");

        Page<Comment> comments = commentRepository.findByParent_Id(parentId, PageRequest.of(page, pageSize));

        ReturnContentsDto<CommentDto> commentsDto = new ReturnContentsDto<>("comments retrieved successfully",
                comments.getContent().stream()
                        .map(comment -> new CommentDto(
                                comment.getId(),
                                comment.getContent(),
                                comment.getCreatedAt(),
                                Map.of("id", comment.getUser().getUserId().toString(),
                                        "username", comment.getUser().getUsername())
                        )).toList());

        if (comments.isEmpty())
            commentsDto.setMessage("No comments found for the given parentId");

        return commentsDto;
    }

}
