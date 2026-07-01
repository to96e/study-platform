package servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.*;
import repository.JdbcTestRepository;
import service.TestService;
import service.TestServiceImpl;

import java.io.IOException;
import java.util.List;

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
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        resp.setContentType("application/json; charset=UTF-8");

        try {
            if (path == null || path.equals("/")) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing action");
                return;
            }

            // GET /test/api/all - получить все тесты с статистикой
            if (path.startsWith("/api/all")) {
                List<Test> tests = testService.getAllTests();
                mapper.writeValue(resp.getWriter(), tests);
            }

            // GET /test/api/topic/{topicId} - получить список тестов по теме
            if (path.startsWith("/api/topic/")) {
                int topicId = Integer.parseInt(path.substring("/api/topic/".length()));
                List<Test> tests = testService.getTestsByTopic(topicId);
                mapper.writeValue(resp.getWriter(), tests);
            }

            // GET /test/api/start?testId=1&userId=1 - начать новую попытку
            else if (path.equals("/api/start")) {
                int testId = Integer.parseInt(req.getParameter("testId"));
                int userId = Integer.parseInt(req.getParameter("userId")); // Пока берем из параметров
                TestAttempt attempt = testService.startTest(userId, testId);
                mapper.writeValue(resp.getWriter(), attempt);
            }
            // GET /test/api/questions/{testId} - получить вопросы с ответами для теста
            else if (path.startsWith("/api/questions/")) {
                int testId = Integer.parseInt(path.substring("/api/questions/".length()));
                List<Question> questions = testService.getQuestionsWithOptions(testId);
                mapper.writeValue(resp.getWriter(), questions);
            }
            // GET /test/attempt/{attemptId} - страница прохождения теста
            else if (path.startsWith("/attempt/")) {
                req.getRequestDispatcher("/test-page.html").forward(req, resp);
            }
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID format");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        resp.setContentType("application/json; charset=UTF-8");

        try {
            // POST /test/api/submit - отправить ответ на вопрос
            if ("/api/submit".equals(path)) {
                int attemptId = Integer.parseInt(req.getParameter("attemptId"));
                int questionId = Integer.parseInt(req.getParameter("questionId"));
                String userResponse = req.getParameter("response"); // В реальности читать из тела запроса

                testService.submitAnswer(attemptId, questionId, userResponse);
                resp.getWriter().write("{\"status\": \"ok\"}");
            }
            // POST /test/api/finish - завершить тест
            else if ("/api/finish".equals(path)) {
                int attemptId = Integer.parseInt(req.getParameter("attemptId"));
                TestAttempt attempt = testService.finishTest(attemptId);
                mapper.writeValue(resp.getWriter(), attempt);
            }
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid parameters");
        }
    }
}