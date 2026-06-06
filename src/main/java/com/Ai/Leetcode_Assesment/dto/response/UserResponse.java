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
public class UserResponse {
    private Long id;
    private String userName;
    private String email;
    private String leetcodeUserName;
    private Integer points;
    private Integer streak;
    private Integer level;
    private LocalDateTime createdAt;

}
