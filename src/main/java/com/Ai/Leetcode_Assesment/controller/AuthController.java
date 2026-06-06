package com.Ai.Leetcode_Assesment.controller;


import com.Ai.Leetcode_Assesment.dto.request.LoginRequest;
import com.Ai.Leetcode_Assesment.dto.request.RegisterRequest;
import com.Ai.Leetcode_Assesment.dto.response.AuthResponse;
import com.Ai.Leetcode_Assesment.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController{
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody
                                                 RegisterRequest request){
        return ResponseEntity.ok(authService.register(request));
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest loginRequest
    ){
        return ResponseEntity.ok(authService.login(loginRequest));
    }
}
