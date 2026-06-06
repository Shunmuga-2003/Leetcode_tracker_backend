package com.Ai.Leetcode_Assesment.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ContestResponse {
    private Long id;
    private LocalDateTime  contestDate;
    private Integer totalQuestions;
    private Integer solvedCount;
    private Integer failedCount;
    private Integer totalScore;
    private String status;
    private List<ContestResultResponse> results;
}
