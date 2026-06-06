package com.Ai.Leetcode_Assesment.repository;

import com.Ai.Leetcode_Assesment.entity.User;
import com.Ai.Leetcode_Assesment.entity.UserTopic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserTopicRepository
        extends JpaRepository<UserTopic, Long> {

    List<UserTopic> findByUser(User user);

    Optional<UserTopic> findByUserAndTopicSlug(
            User user, String topicSlug);
}