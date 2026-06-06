package com.Ai.Leetcode_Assesment.repository;

import com.Ai.Leetcode_Assesment.entity.AiReview;
import com.Ai.Leetcode_Assesment.entity.Problem;
import com.Ai.Leetcode_Assesment.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface AiReviewRepository extends JpaRepository<AiReview,Long>{
    Optional<AiReview> findByProblemAndUser(Problem problem, User user);

}
