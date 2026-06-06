package com.Ai.Leetcode_Assesment.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "contest_sessions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContestSession {

    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",
            nullable = false)
    private User user;

    @Column(name = "contest_date",
            nullable = false)
    private LocalDateTime contestDate;

    @Column(name = "total_questions")
    private Integer totalQuestions = 3;

    @Column(name = "solved_count")
    private Integer solvedCount = 0;

    @Column(name = "failed_count")  // ✅ Added!
    private Integer failedCount = 0;

    @Column(name = "total_score")
    private Integer totalScore = 0;

    @Column(name = "time_taken")
    private Integer timeTaken;

    @Enumerated(EnumType.STRING)
    private ContestStatus status =
            ContestStatus.IN_PROGRESS;

    @OneToMany(
            mappedBy = "contestSession",
            cascade = CascadeType.ALL)
    private List<ContestResult> result;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}