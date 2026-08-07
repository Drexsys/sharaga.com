package com.example.sharagaback.forum.models;

import com.example.sharagaback.ratingsystem.models.AvgScore;
import com.example.sharagaback.user.models.User;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;

@Entity
@Table(name="comments")
@NoArgsConstructor
public class Comment extends Content {

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
    @JoinColumn(name = "parent_id", nullable = false)
    private Content parent;

    public Comment(User user, String content, Content parent, AvgScore avgScore) {
        super(user, avgScore);
        this.setContent(content);
        this.parent = parent;
    }

}
