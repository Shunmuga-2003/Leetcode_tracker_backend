package com.Ai.Leetcode_Assesment.controller;

import com.Ai.Leetcode_Assesment.dto.request.ContestSubmitRequest;
import com.Ai.Leetcode_Assesment.dto.response.ContestResponse;
import com.Ai.Leetcode_Assesment.entity.User;
import com.Ai.Leetcode_Assesment.service.ContestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contest")
@RequiredArgsConstructor
public class ContestController {
    private final ContestService contestService;
    @GetMapping("/status")
    public ResponseEntity<Boolean> isContestDay(){
        return ResponseEntity.ok(contestService.isContestDay());
    }
    @PostMapping("/start")
    public ResponseEntity<ContestResponse> startContest(@AuthenticationPrincipal User user){
        return ResponseEntity.ok(contestService.startContest(user));
    }
    @PostMapping("/submit")
    public ResponseEntity<ContestResponse>
    submitProblem(
            @RequestBody
            ContestSubmitRequest request,
            @AuthenticationPrincipal
            User user) {
        return ResponseEntity.ok(
                contestService.submitProblem(
                        request, user));
    }
}
