package com.Ai.Leetcode_Assesment.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DashboardResponse {
    private UserResponse user;
    private Integer totalSolved;
    private Integer easySolved;
    private Integer mediumSolved;
    private Integer hardSolved;
    private Integer currentStreak;
    private Integer totalPoints;
    private Integer level;
    private List<ProblemResponse> weekProblems;
    private List<ContestResponse> recentContests;
    private Map<String,Integer> weeklyChart;

}
