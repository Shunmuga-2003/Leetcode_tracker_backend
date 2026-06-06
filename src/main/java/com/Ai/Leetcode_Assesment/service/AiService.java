package com.Ai.Leetcode_Assesment.service;

import com.Ai.Leetcode_Assesment.dto.request.AiReviewRequest;
import com.Ai.Leetcode_Assesment.dto.response.AiReviewResponse;
import com.Ai.Leetcode_Assesment.entity.AiReview;
import com.Ai.Leetcode_Assesment.entity.Problem;
import com.Ai.Leetcode_Assesment.entity.User;
import com.Ai.Leetcode_Assesment.exception.ResourceNotFoundException;
import com.Ai.Leetcode_Assesment.repository.AiReviewRepository;
import com.Ai.Leetcode_Assesment.repository.ProblemRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
@Slf4j
public class AiService {

    private final AiReviewRepository
            aiReviewRepository;
    private final ProblemRepository
            problemRepository;
    private final WebClient webClient;

    @Value("${groq.api.key}")
    private String groqApiKey;

    @Value("${groq.api.url}")
    private String groqApiUrl;

    @Value("${groq.model}")
    private String groqModel;

    public AiReviewResponse reviewCode(
            AiReviewRequest request,
            User user) {

        String review = getGroqReview(request);
        Map<String, String> complexity =
                getGroqComplexity(request);

        Problem problem = problemRepository
                .findById(request.getProblemId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Problem not found!"));

        AiReview aiReview = AiReview.builder()
                .problem(problem)
                .user(user)
                .code(request.getCode())
                .language(request.getLanguage())
                .review(review)
                .timeComplexity(
                        complexity.get("time"))
                .spaceComplexity(
                        complexity.get("space"))
                .score(extractScore(review))
                .improvements(
                        complexity.get("explanation"))
                .build();

        aiReviewRepository.save(aiReview);

        return AiReviewResponse.builder()
                .id(aiReview.getId())
                .review(aiReview.getReview())
                .timeComplexity(
                        aiReview.getTimeComplexity())
                .spaceComplexity(
                        aiReview.getSpaceComplexity())
                .score(aiReview.getScore())
                .improvements(
                        aiReview.getImprovements())
                .createdAt(aiReview.getCreatedAt())
                .build();
    }

    private String getGroqReview(
            AiReviewRequest request) {
        String prompt = String.format(
                "Review this %s solution for '%s':\n\n%s\n\n"
                        + "Check: 1.Logic correct? "
                        + "2.Edge cases? 3.Code quality? "
                        + "4.Score out of 100? "
                        + "5.Improvements needed?",
                request.getLanguage(),
                request.getProblemTitle(),
                request.getCode());

        return callGroq(prompt);
    }

    private Map<String, String>
    getGroqComplexity(
            AiReviewRequest request) {
        try {
            String prompt = String.format(
                    "Analyze this %s code:\n\n%s\n\n"
                            + "Return ONLY valid JSON: "
                            + "{\"time\":\"O(?)\","
                            + "\"space\":\"O(?)\","
                            + "\"explanation\":\"brief\"}",
                    request.getLanguage(),
                    request.getCode());

            String response = callGroq(prompt);
            log.info("Complexity response: {}",
                    response);

            ObjectMapper mapper =
                    new ObjectMapper();

            // Find JSON in response
            int start = response.indexOf("{");
            int end = response
                    .lastIndexOf("}") + 1;

            if (start >= 0 && end > start) {
                String json = response
                        .substring(start, end);
                return mapper.readValue(
                        json, Map.class);
            }

        } catch (Exception e) {
            log.error("Complexity error: {}",
                    e.getMessage());
        }

        return Map.of(
                "time", "O(?)",
                "space", "O(?)",
                "explanation",
                "Analysis unavailable"
        );
    }

    private String callGroq(String prompt) {
        try {
            ObjectMapper mapper =
                    new ObjectMapper();

            String escapedPrompt =
                    mapper.writeValueAsString(prompt);

            String requestBody =
                    "{\"model\":\"" + groqModel + "\","
                            + "\"messages\":["
                            + "{\"role\":\"user\","
                            + "\"content\":" + escapedPrompt
                            + "}],"
                            + "\"temperature\":0.1,"
                            + "\"max_tokens\":1000}";

            log.info("Groq request: {}",
                    requestBody);

            String response = webClient.post()
                    .uri(groqApiUrl)
                    .header("Content-Type",
                            "application/json")
                    .header("Authorization",
                            "Bearer " + groqApiKey)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            log.info("Groq response: {}",
                    response);

            JsonNode root =
                    mapper.readTree(response);

            return root
                    .path("choices")
                    .get(0)
                    .path("message")
                    .path("content")
                    .asText();

        } catch (Exception e) {
            log.error("Groq API error: {}",
                    e.getMessage());
            return "Analysis unavailable.";
        }
    }

    private Integer extractScore(
            String review) {
        try {
            Pattern pattern = Pattern.compile(
                    "(\\d+)/100");
            Matcher matcher =
                    pattern.matcher(review);
            if (matcher.find()) {
                return Integer.parseInt(
                        matcher.group(1));
            }
        } catch (Exception e) {
            log.error("Score extract error");
        }
        return 75;
    }
}