package service;

import model.*;
import repository.TestRepository;

import java.util.Arrays;
import java.util.List;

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

        // Проверяем ответ в зависимости от типа вопроса
        if (question.getAnswerOptions() != null && !question.getAnswerOptions().isEmpty()) {
            // Для вопросов с вариантами ответов (single_choice, multiple_choice, code_analysis)
            List<AnswerOption> correctOptions = question.getAnswerOptions().stream()
                    .filter(AnswerOption::isCorrect)
                    .toList();

            if (question.getType().equals("multiple_choice")) {
                // Для multiple_choice - проверяем, что выбраны все правильные и только правильные
                List<String> userAnswers = Arrays.asList(userResponse.split(","));
                List<String> correctTexts = correctOptions.stream()
                        .map(AnswerOption::getText)
                        .toList();
                isCorrect = userAnswers.size() == correctTexts.size() &&
                        userAnswers.containsAll(correctTexts);
            } else {
                // Для single_choice и code_analysis - проверяем, что выбран правильный вариант
                isCorrect = correctOptions.stream()
                        .anyMatch(opt -> opt.getText().equals(userResponse));
            }

            // Определяем errorType, если ответ неверный
            if (!isCorrect) {
                errorType = question.getAnswerOptions().stream()
                        .filter(opt -> !opt.isCorrect() && opt.getText().equals(userResponse))
                        .map(AnswerOption::getErrorType)
                        .findFirst()
                        .orElse(null);
            }
        } else if (question.getExpectedAnswer() != null) {
            // Для fill_gap и sequence
            isCorrect = userResponse.trim().equalsIgnoreCase(question.getExpectedAnswer().trim());
        }

        System.out.println("Question " + questionId + ": userResponse=" + userResponse +
                ", isCorrect=" + isCorrect + ", errorType=" + errorType);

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
}