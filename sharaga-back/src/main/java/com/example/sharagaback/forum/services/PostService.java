package com.example.sharagaback.forum.services;

import com.example.sharagaback.forum.dtos.PostCreateDto;
import com.example.sharagaback.forum.dtos.PostDto;
import com.example.sharagaback.forum.dtos.ReturnContentsDto;
import com.example.sharagaback.forum.models.Post;
import com.example.sharagaback.forum.repositories.ContentRepository;
import com.example.sharagaback.forum.repositories.PostRepository;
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
public class PostService extends ContentService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository, AuthService authService,
                       ContentRepository contentRepository, AvgScoreService avgScoreService,
                       ReportRepository reportRepository) {
        super(authService, contentRepository, avgScoreService, reportRepository);
        this.postRepository = postRepository;
    }

    public Long create(PostCreateDto body) {
        return postRepository
                .save(new Post(getAuthenticatedUser(), body.getTitle(),
                        body.getContent(), createAvgScore())).getId();
    }

    public ReturnContentsDto<Page<PostDto>> getPosts(Integer page, Integer pageSize) {
        validatePage(page, pageSize);

        Page<Post> posts = postRepository.findAll(PageRequest.of(page, pageSize));

        return new ReturnContentsDto<>("posts retrieved successfully",
                posts.map(post -> new PostDto(
                        post.getId(),
                        post.getAvgScore().getAverage(),
                        post.getTitle(),
                        "",
                        post.getCreatedAt(),
                        Map.of("id", post.getUser().getUserId().toString(),
                                "username", post.getUser().getUsername()),
                        reportRepository.countReportByContent(post)
                )));
    }

    public ReturnContentsDto<PostDto> getPost(Long id) {
        Post post = postRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Post not found"));

        return new ReturnContentsDto<>("Post retrieved successfully",
                new PostDto(
                    post.getId(),
                    post.getAvgScore().getAverage(),
                    post.getTitle(),
                    post.getContent(),
                    post.getCreatedAt(),
                    Map.of("id", post.getUser().getUserId().toString(),
                            "username", post.getUser().getUsername()),
                    reportRepository.countReportByContent(post)
                )
        );
    }

}
