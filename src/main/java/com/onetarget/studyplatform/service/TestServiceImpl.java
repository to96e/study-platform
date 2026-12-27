package com.onetarget.studyplatform.service;

import com.onetarget.studyplatform.model.*;
import com.onetarget.studyplatform.repository.JdbcTestRepository;
import com.onetarget.studyplatform.repository.TestRepository;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TestServiceImpl implements TestService {

    private final TestRepository testRepository;

    public TestServiceImpl(TestRepository testRepository) {
        this.testRepository = testRepository;
    }

    @Override
    public List<Test> getAllTests(){
        return testRepository.findAll();
    }

    @Override
    public List<Test> getTestsByTopic(Integer topicId) {
        return testRepository.findTestsByTopicId(topicId);
    }

    @Override
    public TestAttempt startTest(Integer userId, Integer testId) {
        return testRepository.startAttempt(userId, testId);
    }

    @Override
    public void submitAnswer(Integer attemptId, Integer questionId, String userResponse) {
        Question question = getQuestionById(questionId);
        if (question == null) {
            throw new RuntimeException("Question not found: " + questionId);
        }

        boolean isCorrect = false;
        String errorType = null;

        System.out.println("=== Checking answer ===");
        System.out.println("Question ID: " + questionId);
        System.out.println("Question type: " + question.getType());
        System.out.println("User response: " + userResponse);

        if (question.getAnswerOptions() != null && !question.getAnswerOptions().isEmpty()) {
            if ("multiple_choice".equals(question.getType())) {
                // Для multiple_choice: userResponse содержит ID через запятую
                List<Integer> selectedIds = Arrays.stream(userResponse.split(","))
                        .map(String::trim)
                        .map(Integer::parseInt)
                        .collect(Collectors.toList());

                List<AnswerOption> correctOptions = question.getAnswerOptions().stream()
                        .filter(AnswerOption::isCorrect)
                        .collect(Collectors.toList());

                List<Integer> correctIds = correctOptions.stream()
                        .map(AnswerOption::getId)
                        .collect(Collectors.toList());

                System.out.println("Selected IDs: " + selectedIds);
                System.out.println("Correct IDs: " + correctIds);

                // Все выбранные - правильные?
                boolean allSelectedAreCorrect = selectedIds.stream()
                        .allMatch(id -> correctIds.contains(id));

                // Все правильные выбраны?
                boolean allCorrectAreSelected = correctIds.stream()
                        .allMatch(id -> selectedIds.contains(id));

                isCorrect = allSelectedAreCorrect && allCorrectAreSelected;

                if (!isCorrect) {
                    // Определяем errorType
                    List<Integer> incorrectSelected = selectedIds.stream()
                            .filter(id -> !correctIds.contains(id))
                            .collect(Collectors.toList());

                    if (!incorrectSelected.isEmpty()) {
                        errorType = question.getAnswerOptions().stream()
                                .filter(opt -> incorrectSelected.contains(opt.getId()))
                                .map(AnswerOption::getErrorType)
                                .findFirst()
                                .orElse(null);
                    }
                }

            } else if ("sequence".equals(question.getType())) {
                // Для sequence: сравниваем порядок
                if (question.getExpectedAnswer() != null) {
                    String expectedOrder = question.getExpectedAnswer().trim();
                    String userOrder = userResponse.trim();
                    isCorrect = expectedOrder.equalsIgnoreCase(userOrder);
                }
            } else {
                // Для single_choice, code_analysis
                AnswerOption selectedOption = question.getAnswerOptions().stream()
                        .filter(opt -> opt.getText().equals(userResponse))
                        .findFirst()
                        .orElse(null);

                if (selectedOption != null) {
                    isCorrect = selectedOption.isCorrect();
                    errorType = selectedOption.getErrorType();
                }
            }
        } else if (question.getExpectedAnswer() != null) {
            // Для fill_gap, sequence
            isCorrect = userResponse.trim().equalsIgnoreCase(question.getExpectedAnswer().trim());
        }

        System.out.println("isCorrect: " + isCorrect);

        UserAnswer userAnswer = new UserAnswer();
        userAnswer.setAttemptId(attemptId);
        userAnswer.setQuestionId(questionId);
        userAnswer.setUserResponse(userResponse);
        userAnswer.setCorrect(isCorrect);
        userAnswer.setErrorType(errorType);

        testRepository.saveUserAnswer(userAnswer);
    }

    private boolean checkAnswer(Question question, String userResponse) {
        // Логика проверки в зависимости от типа вопроса
        switch (question.getType()) {
            case "single_choice":
                return question.getAnswerOptions().stream()
                        .anyMatch(opt -> opt.isCorrect() && opt.getText().equals(userResponse));
            case "fill_gap":
                return userResponse.trim().equalsIgnoreCase(question.getExpectedAnswer().trim());
            case "sequence":
                return userResponse.trim().equalsIgnoreCase(question.getExpectedAnswer().trim());
            // Добавьте другие типы по аналогии
            default:
                return false;
        }
    }

    @Override
    public TestAttempt finishTest(Integer attemptId) {
        return testRepository.completeAttempt(attemptId);
    }

    @Override
    public TestAttempt getAttempt(Integer attemptId) {
        return testRepository.findAttemptById(attemptId).orElse(null);
    }

    @Override
    public List<Question> getQuestionsWithOptions(Integer testId) {
        List<Question> questions = testRepository.findQuestionsByTestId(testId);
        for (Question q : questions) {
            q.setAnswerOptions(testRepository.findAnswerOptionsByQuestionId(q.getId()));
        }
        return questions;
    }

    @Override
    public Question getQuestionById(Integer questionId) {
        return testRepository.findQuestionById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found: " + questionId));
    }

    @Override
    public Map<Integer, TestAttempt> getLastAttempts(Integer userId) {
        return ((JdbcTestRepository) testRepository).getLastAttemptsForTests(userId);
    }
}