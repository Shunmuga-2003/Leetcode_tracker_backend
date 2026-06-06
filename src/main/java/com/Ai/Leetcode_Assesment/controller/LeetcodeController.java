package com.Ai.Leetcode_Assesment.controller;

import com.Ai.Leetcode_Assesment.dto.request.ManualProblemRequest;
import com.Ai.Leetcode_Assesment.dto.response.ProblemResponse;
import com.Ai.Leetcode_Assesment.entity.User;
import com.Ai.Leetcode_Assesment.service.LeetcodeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leetcode")
@RequiredArgsConstructor
public class LeetcodeController {

    private final LeetcodeService leetcodeService;

    // Auto fetch from LeetCode
    @PostMapping("/fetch")
    public ResponseEntity<List<ProblemResponse>>
    fetchProblems(
            @AuthenticationPrincipal
            User user) {
        return ResponseEntity.ok(
                leetcodeService
                        .fetchWeeklyProblems(user));
    }

    // ✅ Manual add problem
    @PostMapping("/add")
    public ResponseEntity<ProblemResponse>
    addProblem(
            @Valid @RequestBody
            ManualProblemRequest request,
            @AuthenticationPrincipal
            User user) {
        return ResponseEntity.ok(
                leetcodeService
                        .addManualProblem(user, request));
    }

    // Get this week problems
    @GetMapping("/problems")
    public ResponseEntity<List<ProblemResponse>>
    getWeekProblems(
            @AuthenticationPrincipal
            User user) {
        return ResponseEntity.ok(
                leetcodeService
                        .getWeekProblems(user));
    }
}