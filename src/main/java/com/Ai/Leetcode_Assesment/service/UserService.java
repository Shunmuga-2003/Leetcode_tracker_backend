package com.Ai.Leetcode_Assesment.service;

import com.Ai.Leetcode_Assesment.dto.response.UserResponse;
import com.Ai.Leetcode_Assesment.entity.User;
import com.Ai.Leetcode_Assesment.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    public UserResponse getProfile(User user){
        return UserResponse.builder().
                id(user.getId()).
                userName(user.getUsername())
                .email(user.getEmail())
                .leetcodeUserName(user.getLeetcodeUsername())
                .points(user.getPoints())
                .streak(user.getStreak())
                .level(user.getLevel())
                .createdAt(user.getCreatedAt())
                .build();
    }
    public UserResponse updateLeetcodeUsername(User user,String leetcodeUsername){
        user.setLeetcodeUsername(leetcodeUsername);
        userRepository.save(user);
        return getProfile(user);
    }
}
