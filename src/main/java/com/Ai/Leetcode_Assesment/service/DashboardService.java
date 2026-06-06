package com.Ai.Leetcode_Assesment.service;

import com.Ai.Leetcode_Assesment.dto.response.ContestResponse;
import com.Ai.Leetcode_Assesment.dto.response.DashboardResponse;
import com.Ai.Leetcode_Assesment.dto.response.ProblemResponse;
import com.Ai.Leetcode_Assesment.dto.response.UserResponse;
import com.Ai.Leetcode_Assesment.entity.ContestSession;
import com.Ai.Leetcode_Assesment.entity.Difficulty;
import com.Ai.Leetcode_Assesment.entity.Problem;
import com.Ai.Leetcode_Assesment.entity.User;
import com.Ai.Leetcode_Assesment.repository.ContestSessionRepository;
import com.Ai.Leetcode_Assesment.repository.ProblemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class DashboardService {
    private final ProblemRepository problemRepository;
    private final ContestSessionRepository contestSessionRepository;
    public DashboardResponse getDashboard(User user){
        LocalDate weekStart=LocalDate.now().with(DayOfWeek.MONDAY);
        List<Problem> weekProblems=problemRepository.findByUserAndWeekStart(user,weekStart);
        long easy = weekProblems.stream().filter(problem -> problem.getDifficulty() == Difficulty.EASY).count();
        long medium = weekProblems.stream().filter(problem -> problem.getDifficulty() == Difficulty.MEDIUM).count();
        long hard = weekProblems.stream().filter(problem -> problem.getDifficulty() == Difficulty.HARD).count();
        Map<String, Integer> weeklyChart =
                new LinkedHashMap<>();
        weeklyChart.put("MON", 0);
        weeklyChart.put("TUE", 0);
        weeklyChart.put("WED", 0);
        weeklyChart.put("THU", 0);
        weeklyChart.put("FRI", 0);

        weekProblems.forEach(p -> {
            String day = p.getDaySolved()
                    .substring(0, 3)
                    .toUpperCase();
            weeklyChart.merge(
                    day, 1, Integer::sum);
        });

        // Recent 5 contests
        List<ContestSession> recentContests =
                contestSessionRepository
                        .findByUserOrderByContestDateDesc(
                                user)
                        .stream()
                        .limit(5)
                        .collect(Collectors.toList());
        return DashboardResponse.builder()
                .user(UserResponse.builder()
                        .id(user.getId())
                        .userName(user.getUsername())
                        .email(user.getEmail())
                        .leetcodeUserName(
                                user.getLeetcodeUsername())
                        .points(user.getPoints())
                        .streak(user.getStreak())
                        .level(user.getLevel())
                        .build())
                .totalSolved(weekProblems.size())
                .easySolved((int) easy)
                .mediumSolved((int) medium)
                .hardSolved((int) hard)
                .currentStreak(user.getStreak())
                .totalPoints(user.getPoints())
                .level(user.getLevel())
                .weekProblems(weekProblems.stream()
                        .map(p -> ProblemResponse
                                .builder()
                                .id(p.getId())
                                .title(p.getTitle())
                                .slug(p.getSlug())
                                .difficulty(
                                        p.getDifficulty().name())
                                .daySolved(p.getDaySolved())
                                .solvedAt(p.getSolvedAt())
                                .build())
                        .collect(Collectors.toList()))
                .recentContests(recentContests
                        .stream()
                        .map(c -> ContestResponse
                                .builder()
                                .id(c.getId())
                                .contestDate(
                                        c.getContestDate())
                                .solvedCount(
                                        c.getSolvedCount())
                                .failedCount(
                                        c.getFailedCount())
                                .totalScore(
                                        c.getTotalScore())
                                .status(
                                        c.getStatus().name())
                                .build())
                        .collect(Collectors.toList()))
                .weeklyChart(weeklyChart)
                .build();
    }
}
