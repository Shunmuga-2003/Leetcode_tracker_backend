package com.Ai.Leetcode_Assesment.repository;

import com.Ai.Leetcode_Assesment.entity.Problem;
import com.Ai.Leetcode_Assesment.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ProblemRepository extends JpaRepository<Problem,Long> {
    List<Problem> findByUserAndWeekStart(User user, LocalDate weekStart);
    boolean existsByUserAndSlugAndWeekStart(User user,String slug,LocalDate weekStart);



}
