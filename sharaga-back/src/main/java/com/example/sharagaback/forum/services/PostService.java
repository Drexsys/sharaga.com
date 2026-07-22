package com.example.sharagaback.forum.services;

import com.example.sharagaback.forum.dtos.PostCreateDto;
import com.example.sharagaback.forum.dtos.PostDto;
import com.example.sharagaback.forum.dtos.ReturnContentsDto;
import com.example.sharagaback.forum.models.Post;
import com.example.sharagaback.forum.repositories.PostRepository;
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
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public void create(PostCreateDto body) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null)
            throw new RuntimeException("User is not authenticated");

        String username = auth.getName();
        User user = userRepository.findUserByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        postRepository.save(new Post(user, body.getTitle(), body.getContent()));
    }

    public ReturnContentsDto<PostDto> getPosts(Integer page, Integer pageSize) {
        if (page < 0 || pageSize < 1)
            throw new IllegalArgumentException("page must be greater than to -1 and pageSize must be greater than 0");
        if (pageSize > 20)
            throw new IllegalArgumentException("pageSize must be less than 21");

        Page<Post> posts = postRepository.findAll(PageRequest.of(page, pageSize));

        ReturnContentsDto<PostDto> postsDto = new ReturnContentsDto<>("posts retrieved successfully",
                posts.getContent().stream()
                .map(post -> new PostDto(
                        post.getId(),
                        post.getTitle(),
                        post.getContent(),
                        post.getCreatedAt(),
                        Map.of("id", post.getUser().getUserId().toString(),
                                "username", post.getUser().getUsername())
                )).collect(Collectors.toList()));

        if (posts.isEmpty()) {
            if (postRepository.count() == 0)
                postsDto.setMessage("No posts found");
            else
                postsDto.setMessage("No posts found in this page");
        }

        return postsDto;
    }

}
