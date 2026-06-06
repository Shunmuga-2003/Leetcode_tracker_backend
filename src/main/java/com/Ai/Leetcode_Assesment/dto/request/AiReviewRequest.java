package com.Ai.Leetcode_Assesment.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AiReviewRequest {
    @NotBlank(message = "Code is required")
    private String code;

    @NotBlank(message="Language is required")
    private String language;

    @NotBlank(message = "Problem title is required")
    private String problemTitle;

    private Long problemId;

}
