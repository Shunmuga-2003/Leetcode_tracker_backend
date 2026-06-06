package com.Ai.Leetcode_Assesment.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "problems")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Problem {

    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",
            nullable = false)
    private User user;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String slug;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Difficulty difficulty;

    @Column(name = "day_solved")
    private String daySolved;

    @Column(name = "week_start")
    private LocalDate weekStart;

    @Column(name = "solved_at")
    private LocalDateTime solvedAt;

    // ✅ New fields added!
    @Column(name = "description",
            columnDefinition = "TEXT")
    private String description;

    @Column(name = "example_testcases",
            columnDefinition = "TEXT")
    private String exampleTestcases;

    @Column(name = "topic_tags")
    private String topicTags;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}