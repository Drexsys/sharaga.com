package com.example.sharagaback.forum.models;

import com.example.sharagaback.user.User;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;

@Entity
@Table(name="comments")
@NoArgsConstructor
public class Comment extends Content {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id", nullable = false)
    private Content parent;

    public Comment(User user, String content, Content parent) {
        super(user);
        this.setContent(content);
        this.parent = parent;
    }

}
