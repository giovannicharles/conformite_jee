package com.nextcommunity.nextlearn.repository;

import com.nextcommunity.nextlearn.entity.TestQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TestQuestionRepository extends JpaRepository<TestQuestion, TestQuestion.TestQuestionId> {
    List<TestQuestion> findByTestId(Long testId);
    Optional<TestQuestion> findByTestIdAndQuestionId(Long testId, Long questionId);
}