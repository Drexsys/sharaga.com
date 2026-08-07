package com.example.sharagaback.forum.models;

import com.example.sharagaback.ratingsystem.models.AvgScore;
import com.example.sharagaback.user.models.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="posts")
@Getter
@Setter
@NoArgsConstructor
public class Post extends Content {

    @Column(nullable = false)
    private String title;

    public Post(User user, String title, String content, AvgScore avgScore) {
        super(user, avgScore);

        this.title = title;
        this.setContent(content);
    }

}
