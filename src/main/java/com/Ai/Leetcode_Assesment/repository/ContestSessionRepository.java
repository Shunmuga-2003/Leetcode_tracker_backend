package com.Ai.Leetcode_Assesment.repository;

import com.Ai.Leetcode_Assesment.entity.ContestSession;
import com.Ai.Leetcode_Assesment.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ContestSessionRepository extends JpaRepository<ContestSession,Long>{
    Optional<ContestSession> findByUserAndContestDate(User user, LocalDateTime date);
    List<ContestSession> findByUserOrderByContestDateDesc(User user);
}
