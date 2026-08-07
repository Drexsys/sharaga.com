package com.example.sharagaback.reportsystem;

import com.example.sharagaback.forum.models.Content;
import com.example.sharagaback.reportsystem.enums.ReportTag;
import com.example.sharagaback.user.models.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "reports")
@Getter
@Setter
@NoArgsConstructor
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private ReportTag reason;

    @Column(nullable = false)
    private String textReason;

    @ManyToOne
    @JoinColumn(name = "content_id", nullable = false)
    private Content content;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "userId")
    private User author;

    @Column(nullable = false)
    private Instant createdAt;

    public Report(ReportTag reason, Content content, User author, String textReason) {
        this.reason = reason;
        this.textReason = textReason;
        this.author = author;
        this.content = content;

        this.createdAt = Instant.now();
    }

}
