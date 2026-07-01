package service;

import model.*;
import repository.TestRepository;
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
        if (question == null) throw new RuntimeException("Question not found");

        boolean isCorrect = checkAnswer(question, userResponse);
        String errorType = null;

        // Определяем тип ошибки, если ответ неверный
        if (!isCorrect) {
            // Логика определения errorType из answer_options, где is_correct = false и совпал userResponse
            // Это упрощенная версия
            errorType = question.getAnswerOptions().stream()
                    .filter(opt -> !opt.isCorrect() && opt.getText().equals(userResponse))
                    .map(AnswerOption::getErrorType)
                    .findFirst().orElse(null);
        }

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
        // Поскольку findQuestionsByTestId получает все вопросы, нам нужен отдельный метод или обходной путь.
        // Для простоты добавим поиск в репозитории (можно реализовать позже).
        // Пока заглушка:
        throw new UnsupportedOperationException("Implement findQuestionById in repository first");
    }
}