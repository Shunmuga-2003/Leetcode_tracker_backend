package com.Ai.Leetcode_Assesment.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "ai_reviews")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AiReview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="problem_id",nullable = false)
    private Problem problem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_id",nullable = false)
    private User user;

    @Column(columnDefinition = "TEXT")
    private String code;

    @Column(nullable = false)
    private String language;

    @Column(name = "review",columnDefinition = "TEXT")
    private String review;

    @Column(name = "time_complexity")
    private String timeComplexity;

    @Column(name="space_complexity")
    private String spaceComplexity;

    @Column(name="improvements",columnDefinition = "TEXT")
    private String improvements;

    @Column(name="created_at")
    private LocalDateTime createdAt;

    private Integer score;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

}
