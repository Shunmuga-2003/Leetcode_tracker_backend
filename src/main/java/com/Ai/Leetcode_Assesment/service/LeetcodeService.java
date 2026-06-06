package com.Ai.Leetcode_Assesment.service;

import com.Ai.Leetcode_Assesment.dto.request.ManualProblemRequest;
import com.Ai.Leetcode_Assesment.dto.response.ProblemResponse;
import com.Ai.Leetcode_Assesment.entity.Difficulty;
import com.Ai.Leetcode_Assesment.entity.Problem;
import com.Ai.Leetcode_Assesment.entity.User;
import com.Ai.Leetcode_Assesment.exception.ResourceNotFoundException;
import com.Ai.Leetcode_Assesment.repository.ProblemRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class LeetcodeService {

    @Value("${leetcode.csrf.token}")
    private String csrfToken;

    private final ProblemRepository
            problemRepository;
    private final PointsService pointsService;
    private final WebClient webClient;

    @Value("${leetcode.session.cookie}")
    private String leetcodeSessionCookie;

    private static final String LEETCODE_GRAPHQL =
            "https://leetcode.com/graphql";

    public List<ProblemResponse>
    fetchWeeklyProblems(User user) {

        String query = String.format("""
            {
                "query": "query recentAcSubmissions($username: String!, $limit: Int!) { recentAcSubmissionList(username: $username, limit: $limit) { title titleSlug timestamp } }",
                "variables": {
                    "username": "%s",
                    "limit": 50
                }
            }
            """, user.getLeetcodeUsername());

        try {
            log.info("Fetching for user: {}",
                    user.getLeetcodeUsername());

            String response = webClient.post()
                    .uri(LEETCODE_GRAPHQL)
                    .header("Content-Type",
                            "application/json")
                    .header("Referer",
                            "https://leetcode.com")
                    .header("Origin",
                            "https://leetcode.com")
                    .header("User-Agent",
                            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                    .header("Cookie",
                            leetcodeSessionCookie)
                    .header("x-csrftoken",
                            "LJQG7xfAytCTS2VOmO08iPOqnSnwtBPf")
                    .bodyValue(query)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            log.info("LeetCode Response: {}",
                    response);

            return parseAndSaveProblems(
                    response, user);

        } catch (Exception e) {
            log.error(
                    "Failed to fetch LeetCode: {}",
                    e.getMessage());
            throw new ResourceNotFoundException(
                    "Failed to fetch problems!");
        }
    }

    private List<ProblemResponse>
    parseAndSaveProblems(
            String response, User user) {

        ObjectMapper mapper = new ObjectMapper();
        List<ProblemResponse> result =
                new ArrayList<>();

        try {
            JsonNode root =
                    mapper.readTree(response);
            JsonNode submissions = root
                    .path("data")
                    .path("recentAcSubmissionList");

            log.info("Submissions found: {}",
                    submissions.size());

            LocalDate weekStart = getWeekStart();
            LocalDate today = LocalDate.now();

            log.info(
                    "Week start: {}, Today: {}",
                    weekStart, today);

            for (JsonNode node : submissions) {
                long timestamp = node
                        .path("timestamp").asLong();
                LocalDate solvedDate =
                        Instant.ofEpochSecond(timestamp)
                                .atZone(ZoneId.systemDefault())
                                .toLocalDate();

                log.info(
                        "Problem: {} solved on: {}",
                        node.path("title").asText(),
                        solvedDate);

                if (!solvedDate.isBefore(weekStart)
                        && !solvedDate.isAfter(today)
                        && isWeekday(solvedDate)) {

                    String slug = node
                            .path("titleSlug").asText();
                    String title = node
                            .path("title").asText();

                    if (!problemRepository
                            .existsByUserAndSlugAndWeekStart(
                                    user, slug,
                                    weekStart)) {

                        Problem problem = Problem
                                .builder()
                                .user(user)
                                .title(title)
                                .slug(slug)
                                .difficulty(
                                        Difficulty.MEDIUM) // ✅ Fixed!
                                .daySolved(solvedDate
                                        .getDayOfWeek()
                                        .name())
                                .weekStart(weekStart)
                                .solvedAt(LocalDateTime
                                        .ofInstant(
                                                Instant
                                                        .ofEpochSecond(
                                                                timestamp),
                                                ZoneId
                                                        .systemDefault()))
                                .build();

                        problemRepository
                                .save(problem);

                        fetchProblemDetails(
                                problem);

                        pointsService.addPoints(
                                user,
                                problem.getDifficulty());

                        result.add(
                                ProblemResponse.builder()
                                        .id(problem.getId())
                                        .title(problem.getTitle())
                                        .slug(problem.getSlug())
                                        .difficulty(problem
                                                .getDifficulty()
                                                .name())
                                        .daySolved(
                                                problem.getDaySolved())
                                        .solvedAt(
                                                problem.getSolvedAt())
                                        .build());
                    }
                }
            }
        } catch (Exception e) {
            log.error("Parse error: {}",
                    e.getMessage());
        }

        return result;
    }

    public void fetchProblemDetails(
            Problem problem) {

        String query = String.format("""
            {
                "query": "query questionContent($titleSlug: String!) { question(titleSlug: $titleSlug) { difficulty content exampleTestcases topicTags { name } } }",
                "variables": {
                    "titleSlug": "%s"
                }
            }
            """, problem.getSlug());

        try {
            String response = webClient.post()
                    .uri(LEETCODE_GRAPHQL)
                    .header("Content-Type",
                            "application/json")
                    .header("Referer",
                            "https://leetcode.com")
                    .header("Origin",
                            "https://leetcode.com")
                    .header("User-Agent",
                            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                    .header("Cookie",
                            "LEETCODE_SESSION="
                                    + leetcodeSessionCookie)
                    .bodyValue(query)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            ObjectMapper mapper =
                    new ObjectMapper();
            JsonNode root =
                    mapper.readTree(response);
            JsonNode question = root
                    .path("data")
                    .path("question");

            String diff = question
                    .path("difficulty").asText();
            try {
                problem.setDifficulty(
                        Difficulty.valueOf(diff));
            } catch (Exception e) {
                problem.setDifficulty(
                        Difficulty.MEDIUM); // ✅ Fixed!
            }

            problem.setDescription(
                    question.path("content")
                            .asText());

            problem.setExampleTestcases(
                    question
                            .path("exampleTestcases")
                            .asText());

            JsonNode tags =
                    question.path("topicTags");
            StringBuilder tagNames =
                    new StringBuilder();
            for (JsonNode tag : tags) {
                tagNames.append(
                                tag.path("name").asText())
                        .append(",");
            }
            problem.setTopicTags(
                    tagNames.toString());

            problemRepository.save(problem);

            log.info(
                    "Problem details fetched: {}",
                    problem.getTitle());

        } catch (Exception e) {
            log.error(
                    "Problem details fetch failed: {}",
                    e.getMessage());
        }
    }

    public List<ProblemResponse> getWeekProblems(
            User user) {
        LocalDate weekStart = getWeekStart();
        return problemRepository
                .findByUserAndWeekStart(
                        user, weekStart)
                .stream()
                .map(p -> ProblemResponse.builder()
                        .id(p.getId())
                        .title(p.getTitle())
                        .slug(p.getSlug())
                        .difficulty(
                                p.getDifficulty().name())
                        .daySolved(p.getDaySolved())
                        .solvedAt(p.getSolvedAt())
                        .build())
                .collect(Collectors.toList());
    }
    // Add this method to LeetcodeService.java

    public ProblemResponse addManualProblem(
            User user,
            ManualProblemRequest request) {

        LocalDate weekStart = getWeekStart();

        // Duplicate check
        if (problemRepository
                .existsByUserAndSlugAndWeekStart(
                        user,
                        request.getSlug(),
                        weekStart)) {
            throw new RuntimeException(
                    "Problem already added this week!");
        }

        // Parse difficulty
        Difficulty difficulty;
        try {
            difficulty = Difficulty.valueOf(
                    request.getDifficulty());
        } catch (Exception e) {
            difficulty = Difficulty.MEDIUM;
        }

        // Get today's day
        String daySolved = LocalDate.now()
                .getDayOfWeek().name();

        Problem problem = Problem.builder()
                .user(user)
                .title(request.getTitle())
                .slug(request.getSlug())
                .difficulty(difficulty)
                .daySolved(daySolved)
                .weekStart(weekStart)
                .solvedAt(LocalDateTime.now())
                .build();

        problemRepository.save(problem);

        // Add points
        pointsService.addPoints(
                user, difficulty);

        // Fetch problem details
        fetchProblemDetails(problem);

        log.info("Manual problem added: {}",
                request.getTitle());

        return ProblemResponse.builder()
                .id(problem.getId())
                .title(problem.getTitle())
                .slug(problem.getSlug())
                .difficulty(problem.getDifficulty().name())
                .daySolved(problem.getDaySolved())
                .solvedAt(problem.getSolvedAt())
                .build();
    }

    private boolean isWeekday(LocalDate date) {
        DayOfWeek day = date.getDayOfWeek();
        return day != DayOfWeek.SATURDAY
                && day != DayOfWeek.SUNDAY;
    }

    public LocalDate getWeekStart() {
        return LocalDate.now()
                .with(DayOfWeek.MONDAY);
    }
}