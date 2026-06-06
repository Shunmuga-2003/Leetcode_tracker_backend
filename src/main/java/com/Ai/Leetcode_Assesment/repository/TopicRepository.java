package com.Ai.Leetcode_Assesment.repository;

import com.Ai.Leetcode_Assesment.entity.Topic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TopicRepository
        extends JpaRepository<Topic, Long> {

    Optional<Topic> findBySlug(String slug);
}
