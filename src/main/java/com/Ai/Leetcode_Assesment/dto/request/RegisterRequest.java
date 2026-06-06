package com.Ai.Leetcode_Assesment.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message="Username is required")
    private String userName;

    @NotBlank(message = "password is required")
    @Email(message = "Invalid email")
    private String email;

    @NotBlank(message = "password is required")
    @Size(min = 6,message = "Password must be atlease 6 characters")
    private String password;

    @NotBlank(message = "Leetcode userName is required")
    private String leetcodeUsername;
}
