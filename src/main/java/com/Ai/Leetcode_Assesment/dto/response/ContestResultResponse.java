package com.Ai.Leetcode_Assesment.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ContestResultResponse {
    private Long id;
    private String problemTitle;
    private String difficulty;
    private String status;
    private Integer timeTaken;
    private Integer score;
    private AiReviewResponse aiReview;
}
