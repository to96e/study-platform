package com.onetarget.studyplatform.service;

import com.onetarget.studyplatform.model.*;

import java.util.List;
import java.util.Map;

public interface TestService {
    List<Test> getAllTests();
    List<Test> getTestsByTopic(Integer topicId);
    TestAttempt startTest(Integer userId, Integer testId);
    void submitAnswer(Integer attemptId, Integer questionId, String userResponse);
    TestAttempt finishTest(Integer attemptId);
    TestAttempt getAttempt(Integer attemptId);
    List<Question> getQuestionsWithOptions(Integer testId);
    Question getQuestionById(Integer questionId);
    Map<Integer, TestAttempt> getLastAttempts(Integer userId);
}
