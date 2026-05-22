package servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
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
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DURATIONS_AS_TIMESTAMPS);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

//        req.setCharacterEncoding("UTF-8");                                                                              //это изучить
//        resp.setContentType("applcation/json; charset=UTF-8");

        String path = req.getPathInfo();

        if ("/api".equals(path)) {
            resp.setContentType("application/json");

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

//        req.setCharacterEncoding("UTF-8");
//        resp.setContentType("application/json; charset=UTF-8");

        String path = req.getPathInfo();

        if ("/complete".equals(path)) {
            String idParam = req.getParameter("id");
            if (idParam != null) {
                try {
                    service.completeTopic(Integer.parseInt(idParam));
                } catch (Exception e) {
                    resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    resp.getWriter().write(e.getMessage());
                    return;
                }
            }
        }
        // POST /topics (создание темы)
        else {
            String title = req.getParameter("title");
            String description = req.getParameter("description");

            if (title != null && !title.trim().isEmpty()) {
                service.createTopic(title, description);
            }
        }

        resp.sendRedirect(req.getContextPath() + "/topics");
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getPathInfo();

        if ("/delete".equals(path)) {
            String idParam = req.getParameter("id");
            if (idParam != null) {
                try {
                    service.deleteTopic(Integer.parseInt(idParam));
                } catch (Exception e) {
                    resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    resp.getWriter().write(e.getMessage());
                    return;
                }
            }
        }

        resp.sendRedirect(req.getContextPath() + "/topics");
    }
}
