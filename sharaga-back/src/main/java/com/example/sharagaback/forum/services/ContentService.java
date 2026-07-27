package com.example.sharagaback.forum.services;

import com.example.sharagaback.forum.repositories.ContentRepository;
import com.example.sharagaback.user.User;
import com.example.sharagaback.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ContentService {

    protected final UserRepository userRepository;
    protected final ContentRepository contentRepository;

    protected void validatePage(Integer page, Integer pageSize) {
        if (page < 0 || pageSize < 1)
            throw new IllegalArgumentException("page must be greater than to -1 and pageSize must be greater than 0");
        if (pageSize > 20)
            throw new IllegalArgumentException("pageSize must be less than 21");
    }

    protected User getAuthenticatedUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null)
            throw new RuntimeException("User is not authenticated");

        String username = auth.getName();
        return userRepository.findUserByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

}
