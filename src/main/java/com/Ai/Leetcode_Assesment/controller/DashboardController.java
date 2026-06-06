package com.Ai.Leetcode_Assesment.controller;


import com.Ai.Leetcode_Assesment.dto.response.DashboardResponse;
import com.Ai.Leetcode_Assesment.entity.User;
import com.Ai.Leetcode_Assesment.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService
            dashboardService;

    @GetMapping
    public ResponseEntity<DashboardResponse>
    getDashboard(
            @AuthenticationPrincipal
            User user) {
        return ResponseEntity.ok(
                dashboardService
                        .getDashboard(user));
    }
}
