// src/main/java/com.onetarget.studyplatform.repository/TestRepository.java
package com.onetarget.studyplatform.repository;

import com.onetarget.studyplatform.model.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface TestRepository {
    List<Test> findAll();
    List<Test> findTestsByTopicId(Integer topicId);
    Optional<Test> findTestById(Integer testId);
    List<Question> findQuestionsByTestId(Integer testId);
    List<AnswerOption> findAnswerOptionsByQuestionId(Integer questionId);
    Optional<Question> findQuestionById(Integer questionId);
    Map<Integer, TestAttempt> getLastAttemptsForTests(Integer userId);

    // Методы для попыток
    TestAttempt startAttempt(Integer userId, Integer testId);
    void saveUserAnswer(UserAnswer userAnswer);
    TestAttempt completeAttempt(Integer attemptId);
    Optional<TestAttempt> findAttemptById(Integer attemptId);
    List<UserAnswer> findUserAnswersByAttemptId(Integer attemptId);
}