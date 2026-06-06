package com.Ai.Leetcode_Assesment.service;

import com.Ai.Leetcode_Assesment.entity.User;
import com.Ai.Leetcode_Assesment.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SchedulerService {

    private final UserRepository userRepository;
    // private final EmailService emailService; // ← Comment!
    private final LeetcodeService leetcodeService;

    // Friday 9 PM
    @Scheduled(cron = "0 0 21 * * FRI")
    public void sendSaturdayEveningReminder() {
        log.info("Sending Saturday reminders...");
        // sendReminders("SATURDAY"); // ← Comment!
    }

    // Saturday 8 AM
    @Scheduled(cron = "0 0 8 * * SAT")
    public void sendSaturdayMorningReminder() {
        log.info("Saturday contest is live!");
        // sendReminders("SATURDAY"); // ← Comment!
    }

    // Saturday 9 PM
    @Scheduled(cron = "0 0 21 * * SAT")
    public void sendSundayEveningReminder() {
        log.info("Sending Sunday reminders...");
        // sendReminders("SUNDAY"); // ← Comment!
    }

    // Sunday 8 AM
    @Scheduled(cron = "0 0 8 * * SUN")
    public void sendSundayMorningReminder() {
        log.info("Sunday contest is live!");
        // sendReminders("SUNDAY"); // ← Comment!
    }

    // Auto fetch daily midnight
    @Scheduled(cron = "0 0 0 * * *")
    public void fetchDailyProblems() {
        log.info("Auto fetching problems...");
        List<User> users =
                userRepository.findAll();
        users.forEach(user -> {
            try {
                leetcodeService
                        .fetchWeeklyProblems(user);
            } catch (Exception e) {
                log.error(
                        "Fetch failed for: {}",
                        user.getUsername());
            }
        });
    }

    // private void sendReminders(String day) {
    //     List<User> users =
    //         userRepository.findAll();
    //     users.forEach(user -> {
    //         try {
    //             emailService
    //                 .sendContestReminder(
    //                     user, day);
    //         } catch (Exception e) {
    //             log.error(
    //                 "Email failed for: {}",
    //                 user.getUsername());
    //         }
    //     });
    // }
}