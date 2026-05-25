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

        req.setCharacterEncoding("UTF-8");                                                                              //это изучить
        String path = req.getPathInfo();

        if ("/api".equals(path)) {
            resp.setContentType("application/json; charset=UTF-8");

            List<Topic> topics = service.getAllTopics();
            double progress = service.getProgressPercentage();

            Map<String, Object> response = new HashMap<>();
            response.put("topics", topics);
            response.put("progress", progress);

            mapper.writeValue(resp.getWriter(), response);
        }
        else if ("/api/tree".equals(path)) {
            resp.setContentType("application/json; charset=UTF-8");

            List<Topic> tree = service.getTopicTree();
            mapper.writeValue(resp.getWriter(), tree);
        }
        else if (path != null && path.matches("api/\\d+")) {
            resp.setContentType("application/json; charset=UTF-8");

            String strId = path.substring(5);
            Integer intId = Integer.parseInt(strId);

            service.getById(intId).ifPresentOrElse(
                    topic -> {
                        List<Topic> children = service.getChildren(intId);
                        topic.setChildren(children);
                        try {
                            mapper.writeValue(resp.getWriter(), topic);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    },
                    () -> {
                        try {
                            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                            resp.getWriter().write("{\"Error\":\"Topic not found\"}");
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
            );

        } else {
            String forwardPage = "/index.html";
            if ("/content".equals(path)){
                forwardPage = "/content.html";
            } else if (path != null && path.matches("/topic/\\d+")) {
                forwardPage = "topic-page.html";
                req.setAttribute("topicId", path.substring(7));
            }

            req.getRequestDispatcher(forwardPage).forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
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
            resp.sendRedirect(req.getContextPath() + "/topics");
        } else if ("/create".equals(path)){
            String title = req.getParameter("title");
            String description = req.getParameter("description");
            String parentIdParam = req.getParameter("parentId");
            String orderNumParam = req.getParameter("orderNum");

            if (title != null && !title.trim().isEmpty()) {
                Integer parentId = null;
                Integer orderNum = null;

                if (parentIdParam != null && !parentIdParam.isEmpty()){
                    parentId = Integer.parseInt(parentIdParam);
                }
                if (orderNumParam != null && !orderNumParam.isEmpty()){
                    orderNum = Integer.parseInt(orderNumParam);
                }

                service.createTopic(title, description, parentId, orderNum);
            }

            String redirectTo = req.getParameter("redirect");
            if ("content".equals(redirectTo)) {
                resp.sendRedirect(req.getContextPath() + "/topics/content");
            } else {
                resp.sendRedirect(req.getContextPath() + "/topics");
            }
        }
        // POST /topics (создание темы)
        else if ("/".equals(path) || path == null) {
            String title = req.getParameter("title");
            String description = req.getParameter("description");

            if (title != null && !title.trim().isEmpty()) {
                service.createTopic(title, description);
            }

            resp.sendRedirect(req.getContextPath() + "/topics");

//        } else if ("/move".equals(path)) {
//            String idParam = req.getParameter("id");
//            String newParentIdParam = req.getParameter("newParentId");
//
//            if (idParam != null) {
//                try {
//                    Integer topicId = Integer.parseInt(idParam);
//                    Topic topic = service.getById(topicId).orElse(null);
//
//                    if (topic != null) {
//                        if (newParentIdParam != null && !newParentIdParam.isEmpty()) {
//                            topic.setParentId(Integer.parseInt(newParentIdParam));
//                        } else {
//                            topic.setParentId(null); // делаем корневой
//                        }
//                    }
//                } catch (Exception e) {
//                    resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
//                    resp.getWriter().write(e.getMessage());
//                    return;
//                }
//            }
//
//            resp.setStatus(HttpServletResponse.SC_OK);
//        }
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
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
