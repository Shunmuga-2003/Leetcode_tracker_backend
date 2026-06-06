package com.Ai.Leetcode_Assesment.service;
import com.Ai.Leetcode_Assesment.entity.Difficulty;
import com.Ai.Leetcode_Assesment.entity.PointsHistory;
import com.Ai.Leetcode_Assesment.entity.User;
import com.Ai.Leetcode_Assesment.repository.PointsHistoryRepository;
import com.Ai.Leetcode_Assesment.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.Map;
@Service
@RequiredArgsConstructor
@Slf4j
public class PointsService {
    private final UserRepository userRepository;
    private final PointsHistoryRepository pointsHistoryRepository;
    //Give the defualt for the problems
    private static final Map<Difficulty,Integer> PROBLEM_POINTS_MAP= Map.of(
            Difficulty.EASY,10,
            Difficulty.MEDIUM,20,
            Difficulty.HARD,30
    );
    public void addPoints(User user,Difficulty difficulty){
        int points=PROBLEM_POINTS_MAP.getOrDefault(difficulty,10);
        user.setPoints(user.getPoints()+points);
        updateLevel(user);
        userRepository.save(user);
        saveHistory(user,points,"solved "+ difficulty+" problem");
    }
    public void addContestPoints(User user,int timeTaken){
        int points;
        if(timeTaken<=1800) points=100;
        else if(timeTaken<=3600) points=75;
        else if(timeTaken<=5400) points=50;
        else points=25;
        user.setPoints(
                user.getPoints()+points);
        updateLevel(user);
        userRepository.save(user);
        saveHistory(user,points,"Contest problem solved");
    }
    public void updateLevel(User user){
        int points=user.getPoints();
        int level;
        if(points>=5000) level=6;
        else if(points>=2001) level=5;
        else if(points>=1001) level=4;
        else if(points>=501) level=3;
        else if(points>=201) level=2;
        else level=1;
        user.setLevel(level);
    }
    public void addStreakPoints(User user) {
        user.setPoints(user.getPoints() + 5);
        user.setStreak(user.getStreak() + 1);
        updateLevel(user);
        userRepository.save(user);

        saveHistory(user, 5,
                "Daily streak bonus");
    }
    public void deductPoints(
            User user, String reason) {
        int newPoints = Math.max(
                0, user.getPoints() - 10);
        user.setPoints(newPoints);
        userRepository.save(user);
        saveHistory(user, -10, reason);
    }
    private void saveHistory(User user,int points,String action){
        PointsHistory pointsHistory= PointsHistory.builder()
                        .user(user)
                .points(points)
                .action(action)
                .build();
        pointsHistoryRepository.save(pointsHistory);
    }
}
