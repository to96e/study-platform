package servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Topic;
import repository.JdbcStudySessionRepository;
import repository.JdbcTopicRepository;
import service.StudyService;
import service.StudyServiceImpl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/topics/*")
public class TopicServlet extends HttpServlet {

    private StudyService service;
    private ObjectMapper mapper;

    @Override
    public void init(){
        service = new StudyServiceImpl(
                new JdbcTopicRepository(),
                new JdbcStudySessionRepository()
        );
        mapper = new ObjectMapper();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

        String path = req.getPathInfo();

        if ("/api".equals(path)) {
            resp.setContentType("applecation/json");

            List<Topic> topics = service.getAllTopics();
            double progress = service.getProgressPercentage();

            Map<String, Object> response = new HashMap<>();
            response.put("topics", topics);
            response.put("progress", progress);

            mapper.writeValue(resp.getWriter(), response);
        } else {
            req.getRequestDispatcher("index.html").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

        String path = req.getPathInfo();
    }
}
