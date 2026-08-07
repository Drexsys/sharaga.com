package com.example.sharagaback.forum.repositories;

import com.example.sharagaback.forum.models.Content;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentRepository extends JpaRepository<Content, Long> {
}
