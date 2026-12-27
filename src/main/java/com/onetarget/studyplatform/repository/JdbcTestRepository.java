// src/main/java/com.onetarget.studyplatform.repository/JdbcTestRepository.java
package com.onetarget.studyplatform.repository;

import com.onetarget.studyplatform.model.*;
import com.onetarget.studyplatform.util.DatabaseConnectionManager;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;

public class JdbcTestRepository implements TestRepository {

    private final DataSource dataSource;

    public JdbcTestRepository() {
        this.dataSource = DatabaseConnectionManager.getDataSource();
    }

    @Override
    public List<Test> findAll(){
        String sql = "SELECT id, topic_id, title, description, order_num, created_at FROM tests ORDER BY topic_id";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            List<Test> tests = new ArrayList<>();

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    tests.add(mapTest(rs));
                }
                return tests;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to find tests", e);
        }
    }

    @Override
    public List<Test> findTestsByTopicId(Integer topicId) {
        String sql = "SELECT id, topic_id, title, description, order_num, created_at FROM tests WHERE topic_id = ? ORDER BY order_num";
        List<Test> tests = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, topicId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                tests.add(mapTest(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find tests by topic id: " + topicId, e);
        }
        return tests;
    }

    @Override
    public Optional<Test> findTestById(Integer testId) {
        String sql = "SELECT id, topic_id, title, description, order_num, created_at FROM tests WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, testId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return Optional.of(mapTest(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find test by id: " + testId, e);
        }
        return Optional.empty();
    }

    @Override
    public List<Question> findQuestionsByTestId(Integer testId) {
        String sql = "SELECT id, test_id, type, difficulty, text, code_snippet, explanation, points, order_num, expected_answer FROM questions WHERE test_id = ? ORDER BY order_num";
        List<Question> questions = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, testId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                questions.add(mapQuestion(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find questions by test id: " + testId, e);
        }
        return questions;
    }

    @Override
    public List<AnswerOption> findAnswerOptionsByQuestionId(Integer questionId) {
        String sql = "SELECT id, question_id, text, is_correct, feedback, error_type, order_num FROM answer_options WHERE question_id = ? ORDER BY order_num";
        List<AnswerOption> options = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, questionId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                options.add(mapAnswerOption(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find answer options for question: " + questionId, e);
        }
        return options;
    }

    @Override
    public TestAttempt startAttempt(Integer userId, Integer testId) {
        String sql = "INSERT INTO test_attempts (user_id, test_id, started_at, status) " +
                "VALUES (?, ?, ?, 'in_progress')";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, userId);
            stmt.setInt(2, testId);
            stmt.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now()));

            int rows = stmt.executeUpdate();
            System.out.println("Started attempt: userId=" + userId + ", testId=" + testId + ", rows=" + rows);

            ResultSet keys = stmt.getGeneratedKeys();
            if (keys.next()) {
                TestAttempt attempt = new TestAttempt();
                attempt.setId(keys.getInt(1));
                attempt.setUserId(userId);
                attempt.setTestId(testId);
                attempt.setStartedAt(LocalDateTime.now());
                attempt.setStatus("in_progress");

                System.out.println("Created attempt with id: " + attempt.getId());
                return attempt;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to start test attempt", e);
        }
        throw new RuntimeException("Failed to get generated keys for attempt");
    }

    @Override
    public void saveUserAnswer(UserAnswer userAnswer) {
        String sql = "INSERT INTO user_answers (attempt_id, question_id, user_response, is_correct, error_type, answered_at) " +
                "VALUES (?, ?, ?::jsonb, ?, ?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userAnswer.getAttemptId());
            stmt.setInt(2, userAnswer.getQuestionId());

            // Оборачиваем ответ в JSON строку для jsonb поля
            String jsonResponse = "\"" + userAnswer.getUserResponse().replace("\"", "\\\"") + "\"";
            stmt.setString(3, jsonResponse);

            stmt.setBoolean(4, userAnswer.isCorrect());
            stmt.setString(5, userAnswer.getErrorType());
            stmt.setTimestamp(6, Timestamp.valueOf(userAnswer.getAnsweredAt() != null ?
                    userAnswer.getAnsweredAt() : LocalDateTime.now()));

            int rows = stmt.executeUpdate();
            System.out.println("Saved user answer: attemptId=" + userAnswer.getAttemptId() +
                    ", questionId=" + userAnswer.getQuestionId() +
                    ", rows affected=" + rows);

        } catch (SQLException e) {
            throw new RuntimeException("Failed to save user answer", e);
        }
    }

    @Override
    public TestAttempt completeAttempt(Integer attemptId) {
        String sql = "UPDATE test_attempts SET completed_at = ?, status = 'completed', score = (SELECT SUM(q.points) FROM user_answers ua JOIN questions q ON ua.question_id = q.id WHERE ua.attempt_id = ? AND ua.is_correct = true) WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setTimestamp(1, Timestamp.valueOf(java.time.LocalDateTime.now()));
            stmt.setInt(2, attemptId);
            stmt.setInt(3, attemptId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to complete test attempt", e);
        }
        return findAttemptById(attemptId).orElse(null);
    }

    @Override
    public Optional<TestAttempt> findAttemptById(Integer attemptId) {
        String sql = "SELECT id, user_id, test_id, started_at, completed_at, score, status FROM test_attempts WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, attemptId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return Optional.of(mapAttempt(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find attempt by id: " + attemptId, e);
        }
        return Optional.empty();
    }

    @Override
    public List<UserAnswer> findUserAnswersByAttemptId(Integer attemptId) {
        String sql = "SELECT id, attempt_id, question_id, user_response::text, is_correct, error_type, answered_at " +
                "FROM user_answers WHERE attempt_id = ? ORDER BY answered_at";

        List<UserAnswer> userAnswers = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, attemptId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                userAnswers.add(mapUserAnswer(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find user answers by attempt id: " + attemptId, e);
        }

        return userAnswers;
    }

    public Optional<Question> findQuestionById(Integer questionId) {
        String sql = "SELECT id, test_id, type, difficulty, text, code_snippet, explanation, " +
                "points, order_num, expected_answer " +
                "FROM questions WHERE id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, questionId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Question question = mapQuestion(rs);
                // Загружаем варианты ответов
                question.setAnswerOptions(findAnswerOptionsByQuestionId(questionId));
                return Optional.of(question);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find question by id: " + questionId, e);
        }
        return Optional.empty();
    }

    // В JdbcTestRepository.java
    public Map<Integer, TestAttempt> getLastAttemptsForTests(Integer userId) {
        String sql = """
        SELECT DISTINCT ON (test_id) id, user_id, test_id, started_at, completed_at, score, status
        FROM test_attempts 
        WHERE user_id = ? 
        ORDER BY test_id, started_at DESC
    """;

        Map<Integer, TestAttempt> result = new HashMap<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                TestAttempt attempt = mapAttempt(rs);
                result.put(attempt.getTestId(), attempt);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to get last attempts", e);
        }
        return result;
    }

    // --- Helper Methods for Mapping ResultSets ---
    private Test mapTest(ResultSet rs) throws SQLException {
        Test test = new Test();
        test.setId(rs.getInt("id"));
        test.setTopicId(rs.getInt("topic_id"));
        test.setTitle(rs.getString("title"));
        test.setDescription(rs.getString("description"));
        test.setOrderNum(rs.getInt("order_num"));
        test.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return test;
    }

    private Question mapQuestion(ResultSet rs) throws SQLException {
        Question question = new Question();
        question.setId(rs.getInt("id"));
        question.setTestId(rs.getInt("test_id"));
        question.setType(rs.getString("type"));
        question.setDifficulty(rs.getString("difficulty"));
        question.setText(rs.getString("text"));
        question.setCodeSnippet(rs.getString("code_snippet"));
        question.setExplanation(rs.getString("explanation"));
        question.setPoints(rs.getInt("points"));
        question.setOrderNum(rs.getInt("order_num"));
        question.setExpectedAnswer(rs.getString("expected_answer"));
        return question;
    }

    private AnswerOption mapAnswerOption(ResultSet rs) throws SQLException {
        AnswerOption option = new AnswerOption();
        option.setId(rs.getInt("id"));
        option.setQuestionId(rs.getInt("question_id"));
        option.setText(rs.getString("text"));
        option.setCorrect(rs.getBoolean("is_correct"));
        option.setFeedback(rs.getString("feedback"));
        option.setErrorType(rs.getString("error_type"));
        option.setOrderNum(rs.getString("order_num"));
        return option;
    }

    private TestAttempt mapAttempt(ResultSet rs) throws SQLException {
        TestAttempt attempt = new TestAttempt();
        attempt.setId(rs.getInt("id"));
        attempt.setUserId(rs.getInt("user_id"));
        attempt.setTestId(rs.getInt("test_id"));
        attempt.setStartedAt(rs.getTimestamp("started_at").toLocalDateTime());
        Timestamp completedAt = rs.getTimestamp("completed_at");
        if (completedAt != null) attempt.setCompletedAt(completedAt.toLocalDateTime());
        attempt.setScore(rs.getInt("score"));
        attempt.setStatus(rs.getString("status"));
        return attempt;
    }

    private UserAnswer mapUserAnswer(ResultSet rs) throws SQLException {
        UserAnswer userAnswer = new UserAnswer();
        userAnswer.setId(rs.getInt("id"));
        userAnswer.setAttemptId(rs.getInt("attempt_id"));
        userAnswer.setQuestionId(rs.getInt("question_id"));
        // Преобразуем jsonb в строку (::text)
        userAnswer.setUserResponse(rs.getString("user_response"));
        userAnswer.setCorrect(rs.getBoolean("is_correct"));
        userAnswer.setErrorType(rs.getString("error_type"));

        Timestamp answeredAt = rs.getTimestamp("answered_at");
        if (answeredAt != null) {
            userAnswer.setAnsweredAt(answeredAt.toLocalDateTime());
        }

        return userAnswer;
    }
}