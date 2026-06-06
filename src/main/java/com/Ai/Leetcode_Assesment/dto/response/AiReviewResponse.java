package com.Ai.Leetcode_Assesment.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.aspectj.apache.bcel.classfile.LocalVariable;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AiReviewResponse {
    private Long id;
    private String review;
    private String timeComplexity;
    private String spaceComplexity;
    private Integer score;
    private String improvements;
    private LocalDateTime createdAt;
}
