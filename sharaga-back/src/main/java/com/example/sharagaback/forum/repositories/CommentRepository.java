package com.example.sharagaback.forum.repositories;

import com.example.sharagaback.forum.models.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    @EntityGraph(attributePaths = {"parent", "user"})
    Page<Comment> findByParent_Id(Long parentId, Pageable pageable);

}
