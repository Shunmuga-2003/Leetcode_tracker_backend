package com.Ai.Leetcode_Assesment.controller;

import com.Ai.Leetcode_Assesment.dto.response.UserResponse;
import com.Ai.Leetcode_Assesment.entity.User;
import com.Ai.Leetcode_Assesment.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userservice;
    @GetMapping("/profile")
    public ResponseEntity<UserResponse> getProfile(@AuthenticationPrincipal User user){
        return ResponseEntity.ok(userservice.getProfile(user));
    }
    @PutMapping("/leetcode-username")
    public ResponseEntity<UserResponse> updateLeetcodeUsername(@AuthenticationPrincipal User user,@RequestParam String leetcodeUsername){
        return ResponseEntity.ok(userservice.updateLeetcodeUsername(user,leetcodeUsername));
    }
}
