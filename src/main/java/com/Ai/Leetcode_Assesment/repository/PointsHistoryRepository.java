package com.Ai.Leetcode_Assesment.repository;

import com.Ai.Leetcode_Assesment.entity.ContestResult;
import com.Ai.Leetcode_Assesment.entity.ContestSession;
import com.Ai.Leetcode_Assesment.entity.PointsHistory;
import com.Ai.Leetcode_Assesment.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PointsHistoryRepository
        extends JpaRepository<PointsHistory, Long> {

    List<PointsHistory> findByUserOrderByCreatedAtDesc(
            User user);
}
