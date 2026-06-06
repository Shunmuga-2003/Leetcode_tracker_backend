package com.Ai.Leetcode_Assesment.service;
import com.Ai.Leetcode_Assesment.dto.request.LoginRequest;
import com.Ai.Leetcode_Assesment.dto.request.RegisterRequest;
import com.Ai.Leetcode_Assesment.dto.response.AuthResponse;
import com.Ai.Leetcode_Assesment.entity.Role;
import com.Ai.Leetcode_Assesment.entity.User;
import com.Ai.Leetcode_Assesment.exception.UserAlreadyExistsException;
import com.Ai.Leetcode_Assesment.repository.UserRepository;
import com.Ai.Leetcode_Assesment.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    public AuthResponse register(RegisterRequest request){
        if(userRepository.existsByEmail(request.getEmail())){
            throw new UserAlreadyExistsException("Email already exists!");
        }
        if(userRepository.existsByUsername(request.getUserName())){
            throw new UserAlreadyExistsException("Username already exists");
        }
        User user= User.builder()
                .username(request.getUserName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .leetcodeUsername(request.getLeetcodeUsername())
                .points(0)
                .streak(0)
                .level(1)
                .role(Role.USER)
                .build();
        userRepository.save(user);
        String token=jwtService.generateToken(user);
        return AuthResponse.builder()
                .token(token)
                .userName(user.getUsername())
                .email(user.getEmail())
                .points(user.getPoints())
                .level(user.getLevel())
                .leetcodeUsername(user.getLeetcodeUsername())
                .build();
    }
    public AuthResponse login(LoginRequest request){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(),request.getPassword()));
        User user=userRepository.findByEmail(request.getEmail())
                .orElseThrow(()->new ResourceAccessException("User Not Found"));
        String token=jwtService.generateToken(user);
        return AuthResponse.builder()
                .token(token)
                .userName(user.getUsername())
                .email(user.getEmail())
                .points(user.getPoints())
                .level(user.getLevel())
                .leetcodeUsername(user.getLeetcodeUsername())
                .build();
    }
}
