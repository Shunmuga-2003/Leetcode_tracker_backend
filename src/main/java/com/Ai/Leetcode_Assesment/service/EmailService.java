package com.Ai.Leetcode_Assesment.service;


import com.Ai.Leetcode_Assesment.entity.User;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

//@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {
    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;
    public void sendContestReminder(User user, String contestDay){
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setTo(user.getEmail());
            helper.setText(contestDay);
            Context context=new Context();
            context.setVariable("name",user.getUsername());
            context.setVariable("contestDay",contestDay);
            context.setVariable("points",user.getPoints());
            context.setVariable("Streak ",user.getStreak());
            context.setVariable("motivationalQuote",getRandomQuote());
            String html = templateEngine
                    .process(
                            "contest-reminder",
                            context);
            helper.setText(html, true);

            mailSender.send(message);
            log.info("Reminder sent to: {}",
                    user.getEmail());
        }
        catch(Exception e){
            log.error("Failed to send email",e.getMessage());
        }
    }
    private String getSubject(String day) {
        if (day.equals("SATURDAY")) {
            return "🧪 Saturday Contest " +
                    "is Live!";
        }
        return "🏆 Sunday Contest is Live!";
    }
    private String  getRandomQuote(){
        List<String> quotes = List.of(
                "The only way to do great work " +
                        "is to love what you do! 💪",
                "Every expert was once a " +
                        "beginner. Keep going! 🚀",
                "First solve the problem, " +
                        "then write the code! 🎯",
                "Push yourself because no one " +
                        "else will do it for you! 🔥",
                "Dream it. Code it. Ship it! 💻",
                "One problem at a time. " +
                        "You've got this! 🌟"
        );
        return quotes.get(new Random().nextInt(quotes.size()));
    }
}
