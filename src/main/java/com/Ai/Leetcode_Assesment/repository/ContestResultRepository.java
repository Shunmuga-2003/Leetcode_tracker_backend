package com.Ai.Leetcode_Assesment.repository;

import com.Ai.Leetcode_Assesment.entity.ContestResult;
import com.Ai.Leetcode_Assesment.entity.ContestSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContestResultRepository extends JpaRepository<ContestResult,Long>{
    List<ContestResult> findByContestSession(ContestSession contestSession);
}
