package com.Ai.Leetcode_Assesment.dto.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProblemResponse {
    private Long id;
    private String title;
    private String slug;
    private String difficulty;
    private String daySolved;
    private LocalDateTime solvedAt;
    private AiReviewResponse aiReview;
}
