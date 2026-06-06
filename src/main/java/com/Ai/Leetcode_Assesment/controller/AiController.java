package com.Ai.Leetcode_Assesment.controller;

import com.Ai.Leetcode_Assesment.dto.request.AiReviewRequest;
import com.Ai.Leetcode_Assesment.dto.response.AiReviewResponse;
import com.Ai.Leetcode_Assesment.entity.User;
import com.Ai.Leetcode_Assesment.repository.AiReviewRepository;
import com.Ai.Leetcode_Assesment.service.AiService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {
    private final AiService aiService;
    @PostMapping("/review")
    public ResponseEntity<AiReviewResponse> reviewCode(@Valid @RequestBody AiReviewRequest request,
                                                       @AuthenticationPrincipal User user){
        return ResponseEntity.ok(aiService.reviewCode(request,user));
    }
}
