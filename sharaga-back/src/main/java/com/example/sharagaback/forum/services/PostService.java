package com.example.sharagaback.forum.services;

import com.example.sharagaback.forum.dtos.PostCreateDto;
import com.example.sharagaback.forum.dtos.PostDto;
import com.example.sharagaback.forum.dtos.ReturnContentsDto;
import com.example.sharagaback.forum.models.Post;
import com.example.sharagaback.forum.repositories.ContentRepository;
import com.example.sharagaback.forum.repositories.PostRepository;
import com.example.sharagaback.user.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class PostService extends ContentService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository, UserRepository userRepository,
                       ContentRepository contentRepository) {
        super(userRepository, contentRepository);
        this.postRepository = postRepository;
    }

    public void create(PostCreateDto body) {
        postRepository.save(new Post(getAuthenticatedUser(), body.getTitle(), body.getContent()));
    }

    public ReturnContentsDto<PostDto> getPosts(Integer page, Integer pageSize) {
        validatePage(page, pageSize);

        Page<Post> posts = postRepository.findAll(PageRequest.of(page, pageSize));

        return new ReturnContentsDto<>("posts retrieved successfully",
                posts.map(post -> new PostDto(
                        post.getId(),
                        post.getTitle(),
                        post.getContent(),
                        post.getCreatedAt(),
                        Map.of("id", post.getUser().getUserId().toString(),
                                "username", post.getUser().getUsername())
                )));
    }

}
