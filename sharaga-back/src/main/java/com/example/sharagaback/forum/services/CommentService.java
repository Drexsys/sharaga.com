package com.example.sharagaback.forum.services;

import com.example.sharagaback.forum.dtos.CommentCreateDto;
import com.example.sharagaback.forum.dtos.CommentDto;
import com.example.sharagaback.forum.dtos.ReturnContentsDto;
import com.example.sharagaback.forum.models.Comment;
import com.example.sharagaback.forum.models.Content;
import com.example.sharagaback.forum.repositories.CommentRepository;
import com.example.sharagaback.forum.repositories.ContentRepository;
import com.example.sharagaback.ratingsystem.services.AvgScoreService;
import com.example.sharagaback.reportsystem.ReportRepository;
import com.example.sharagaback.reportsystem.ReportService;
import com.example.sharagaback.user.UserRepository;
import com.example.sharagaback.user.services.AuthService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CommentService extends ContentService {

    private final CommentRepository commentRepository;

    public CommentService(AuthService authService, ContentRepository contentRepository,
                          CommentRepository commentRepository, AvgScoreService avgScoreService,
                          ReportRepository reportRepository) {
        super(authService, contentRepository, avgScoreService, reportRepository);
        this.commentRepository = commentRepository;
    }

    public Long create(CommentCreateDto body) {
        Content parent = contentRepository.findById(body.getParentId()).orElseThrow(
                () -> new IllegalArgumentException("Parent content not found"));

        return commentRepository
                .save(new Comment(getAuthenticatedUser(), body.getContent(),
                        parent, createAvgScore())).getId();
    }

    public ReturnContentsDto<Page<CommentDto>> getComments(Integer page, Integer pageSize, Long parentId) {
        validatePage(page, pageSize);

        Page<Comment> comments = commentRepository.findByParent_Id(parentId, PageRequest.of(page, pageSize));

        return new ReturnContentsDto<>("comments retrieved successfully",
                comments.map(comment -> new CommentDto(
                                comment.getId(),
                                comment.getContent(),
                                comment.getCreatedAt(),
                                Map.of("id", comment.getUser().getUserId().toString(),
                                        "username", comment.getUser().getUsername()),
                                comment.getAvgScore().getAverage(),
                                reportRepository.countReportByContent(comment)
                        )));
    }

}
