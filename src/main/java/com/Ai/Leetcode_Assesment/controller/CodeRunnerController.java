package com.Ai.Leetcode_Assesment.controller;


import com.Ai.Leetcode_Assesment.dto.request.CodeRunRequest;
import com.Ai.Leetcode_Assesment.dto.response.CodeRunResponse;
import com.Ai.Leetcode_Assesment.service.CodeRunnerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/code")
@RequiredArgsConstructor
public class CodeRunnerController {
    private final CodeRunnerService codeRunnerService;
    @PostMapping("/run")
    public ResponseEntity<CodeRunResponse> runCode(@Valid @RequestBody CodeRunRequest request){
        return ResponseEntity.ok(codeRunnerService.runCode(request));
    }
}
