package com.Ai.Leetcode_Assesment.dto.request;

import lombok.Data;

@Data
public class ContestSubmitRequest {
    private Long contestSessionId;
    private Long problemId;
    private String code;
    private String language;
    private String status;
    private Integer timeTaken;
}
