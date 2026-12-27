// src/main/java/com.onetarget.studyplatform.servlet/TestServlet.java
package com.onetarget.studyplatform.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.onetarget.studyplatform.model.*;
import com.onetarget.studyplatform.repository.JdbcTestRepository;
import com.onetarget.studyplatform.service.TestService;
import com.onetarget.studyplatform.service.TestServiceImpl;

import java.io.IOException;
import java.util.*;

@WebServlet("/test/*")
public class TestServlet extends HttpServlet {

    private TestService testService;
    private ObjectMapper mapper;

    @Override
    public void init() {
        testService = new TestServiceImpl(new JdbcTestRepository());
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String path = req.getPathInfo();

        System.out.println("=== TestServlet GET ===");
        System.out.println("Path: " + path);
        System.out.println("QueryString: " + req.getQueryString());

        try {
            // GET /test/attempt - страница прохождения теста
            if (path == null || path.equals("/") || path.equals("/attempt")) {
                System.out.println("Forwarding to test-page.html");
                req.getRequestDispatcher("/test-page.html").forward(req, resp);
                return;
            }

            // GET /test/api/all - получить все тесты со статусом
            if ("/api/all".equals(path)) {
                resp.setContentType("application/json; charset=UTF-8");

                int userId = 1; // Временно, потом из сессии
                List<Test> allTests = testService.getAllTests();
                Map<Integer, TestAttempt> lastAttempts = testService.getLastAttempts(userId);

                // Добавляем статус к каждому тесту
                List<Map<String, Object>> testsWithStatus = new ArrayList<>();
                for (Test test : allTests) {
                    Map<String, Object> testMap = new HashMap<>();
                    testMap.put("id", test.getId());
                    testMap.put("topicId", test.getTopicId());
                    testMap.put("title", test.getTitle());
                    testMap.put("description", test.getDescription());
                    testMap.put("orderNum", test.getOrderNum());
                    testMap.put("createdAt", test.getCreatedAt());
                    testMap.put("questionCount", getQuestionCount(test.getId()));

                    TestAttempt lastAttempt = lastAttempts.get(test.getId());
                    if (lastAttempt != null) {
                        testMap.put("completed", "completed".equals(lastAttempt.getStatus()));
                        testMap.put("hasAttempts", true);
                        testMap.put("bestScore", lastAttempt.getScore());
                        testMap.put("lastAttemptId", lastAttempt.getId());
                    } else {
                        testMap.put("completed", false);
                        testMap.put("hasAttempts", false);
                        testMap.put("bestScore", 0);
                    }

                    testsWithStatus.add(testMap);
                }

                mapper.writeValue(resp.getWriter(), testsWithStatus);
                return;
            }

            // GET /test/api/topic/{topicId} - тесты по теме
            if (path.startsWith("/api/topic/")) {
                int topicId = Integer.parseInt(path.substring("/api/topic/".length()));
                resp.setContentType("application/json; charset=UTF-8");
                List<Test> tests = testService.getTestsByTopic(topicId);
                mapper.writeValue(resp.getWriter(), tests);
                return;
            }

            // GET /test/api/start - начать попытку
            if ("/api/start".equals(path)) {
                int testId = Integer.parseInt(req.getParameter("testId"));
                int userId = Integer.parseInt(req.getParameter("userId"));

                resp.setContentType("application/json; charset=UTF-8");
                TestAttempt attempt = testService.startTest(userId, testId);
                mapper.writeValue(resp.getWriter(), attempt);
                return;
            }

            // GET /test/api/questions/{testId} - вопросы теста
            if (path.startsWith("/api/questions/")) {
                int testId = Integer.parseInt(path.substring("/api/questions/".length()));
                resp.setContentType("application/json; charset=UTF-8");
                List<Question> questions = testService.getQuestionsWithOptions(testId);
                mapper.writeValue(resp.getWriter(), questions);
                return;
            }

            // GET /test/api/attempt/{attemptId} - информация о попытке
            if (path.startsWith("/api/attempt/")) {
                int attemptId = Integer.parseInt(path.substring("/api/attempt/".length()));
                resp.setContentType("application/json; charset=UTF-8");
                TestAttempt attempt = testService.getAttempt(attemptId);
                if (attempt != null) {
                    mapper.writeValue(resp.getWriter(), attempt);
                } else {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Attempt not found");
                }
                return;
            }

            // Если ничего не подошло
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Route not found");

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID format");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String path = req.getPathInfo();

        System.out.println("=== TestServlet POST ===");
        System.out.println("Path: " + path);

        try {
            // POST /test/api/submit - отправить ответ
            if ("/api/submit".equals(path)) {
                int attemptId = Integer.parseInt(req.getParameter("attemptId"));
                int questionId = Integer.parseInt(req.getParameter("questionId"));
                String userResponse = req.getParameter("response");

                testService.submitAnswer(attemptId, questionId, userResponse);

                resp.setContentType("application/json; charset=UTF-8");
                resp.getWriter().write("{\"status\": \"ok\"}");
                return;
            }

            // POST /test/api/finish - завершить тест
            if ("/api/finish".equals(path)) {
                int attemptId = Integer.parseInt(req.getParameter("attemptId"));

                resp.setContentType("application/json; charset=UTF-8");
                TestAttempt attempt = testService.finishTest(attemptId);
                mapper.writeValue(resp.getWriter(), attempt);
                return;
            }

            // POST /test/api/create - создать тест
            if ("/api/create".equals(path)) {
                // Читаем JSON из тела запроса
                Map<String, Object> testData = mapper.readValue(req.getReader(), Map.class);

                // Здесь должна быть логика создания теста
                // Пока возвращаем заглушку
                resp.setContentType("application/json; charset=UTF-8");
                resp.getWriter().write("{\"success\": true, \"id\": 1}");
                return;
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
        }
    }

    private int getQuestionCount(Integer testId) {
        try {
            return testService.getQuestionsWithOptions(testId).size();
        } catch (Exception e) {
            return 0;
        }
    }

}