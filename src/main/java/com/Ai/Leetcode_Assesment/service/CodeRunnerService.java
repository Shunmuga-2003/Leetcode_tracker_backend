package com.Ai.Leetcode_Assesment.service;

import com.Ai.Leetcode_Assesment.dto.request.CodeRunRequest;
import com.Ai.Leetcode_Assesment.dto.response.CodeRunResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class CodeRunnerService {

    private final WebClient webClient;

    @Value("${jdoodle.client.id}")
    private String clientId;

    @Value("${jdoodle.client.secret}")
    private String clientSecret;

    @Value("${jdoodle.api.url}")
    private String jdoodleUrl;

    private static final Map<String, String[]>
            LANGUAGE_MAP = Map.of(
            "java", new String[]{"java", "4"},
            "python", new String[]{"python3", "4"},
            "cpp", new String[]{"cpp17", "1"},
            "c", new String[]{"c", "5"},
            "javascript", new String[]{"nodejs", "4"}
    );

    public CodeRunResponse runCode(
            CodeRunRequest request) {
        try {
            String[] langConfig = LANGUAGE_MAP
                    .getOrDefault(
                            request.getLanguage(),
                            new String[]{"java", "4"});

            Map<String, Object> body = Map.of(
                    "clientId", clientId,
                    "clientSecret", clientSecret,
                    "script", request.getCode(),
                    "language", langConfig[0],
                    "versionIndex", langConfig[1],
                    "stdin", request.getStdin() != null
                            ? request.getStdin() : ""
            );

            Map response = webClient.post()
                    .uri(jdoodleUrl)
                    .header("Content-Type",
                            "application/json")
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            String output = response
                    .get("output") != null
                    ? response.get("output").toString()
                    : "";

            boolean success = response
                    .get("statusCode") != null
                    && response.get("statusCode")
                    .equals(200);

            return CodeRunResponse.builder()
                    .output(output)
                    .stderr("")
                    .exitCode(success ? 0 : 1)
                    .success(success)
                    .build();

        } catch (Exception e) {
            log.error("Code run failed: {}",
                    e.getMessage());
            return CodeRunResponse.builder()
                    .output("")
                    .stderr("Execution failed: "
                            + e.getMessage())
                    .exitCode(1)
                    .success(false)
                    .build();
        }
    }
}