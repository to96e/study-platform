package com.onetarget.studyplatform.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.onetarget.studyplatform.exception.TopicNotFoundException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.onetarget.studyplatform.model.Topic;
import com.onetarget.studyplatform.repository.JdbcStudySessionRepository;
import com.onetarget.studyplatform.repository.JdbcTopicRepository;
import com.onetarget.studyplatform.service.StudyService;
import com.onetarget.studyplatform.service.StudyServiceImpl;

import java.io.IOException;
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

        req.setCharacterEncoding("UTF-8");
        String path = req.getPathInfo();
        System.out.println(">>> doGet: pathInfo = '" + path + "'"); // добавить лог

        if ("/api/search".equals(path)) {
            System.out.println(">>> SEARCH BLOCK ENTERED, path=" + path);
            String q = req.getParameter("q");
            resp.setContentType("application/json; charset=UTF-8");
            if (q == null || q.trim().isEmpty()) {
                mapper.writeValue(resp.getWriter(), List.of());
                return;
            }
            List<Topic> results = service.searchTopics(q.trim());
            mapper.writeValue(resp.getWriter(), results);

            return;
        }

        if ("/search".equals(path)) {
            req.getRequestDispatcher("/search.html").forward(req, resp);
            return;
        }

        // 1. API: получить все темы с прогрессом
        if ("/api".equals(path)) {
            resp.setContentType("application/json; charset=UTF-8");
            List<Topic> topics = service.getAllTopics();
            double progress = service.getProgressPercentage();
            Map<String, Object> response = new HashMap<>();
            response.put("topics", topics);
            response.put("progress", progress);
            mapper.writeValue(resp.getWriter(), response);
            return;
        }

        // 2. API: получить дерево тем
        if ("/api/tree".equals(path)) {
            resp.setContentType("application/json; charset=UTF-8");
            List<Topic> tree = service.getTopicTree();
            mapper.writeValue(resp.getWriter(), tree);
            return;
        }

        // 3. API: получить конкретную тему по ID (для JSON)
        if (path != null && path.matches("/api/\\d+")) {
            resp.setContentType("application/json; charset=UTF-8");
            String strId = path.substring(5);                                              // отрезаем "/api/"
            Integer intId = Integer.parseInt(strId);

            service.getById(intId).ifPresentOrElse(
                    topic -> {
                        List<Topic> children = service.getChildren(intId);
                        topic.setChildren(children);                                           // как будто что то не то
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
            return;
        }

        // 4. HTML: страница конкретной темы
        if (path != null && path.matches("/topic/\\d+")) {
            String forwardPage = "/topic-page.html";
            req.setAttribute("topicId", path.substring(7));  // отрезаем "/topic/"
            req.getRequestDispatcher(forwardPage).forward(req, resp);
            return;
        }

        // 5. HTML: страница содержания
        if ("/content".equals(path)) {
            req.getRequestDispatcher("/content.html").forward(req, resp);
            return;
        }

        // 6. По умолчанию: главная страница
        req.getRequestDispatcher("/content.html").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

        System.out.println("=== doPost CALLED! ===");
        System.out.println("Path: " + req.getPathInfo());
        System.out.println("Test regex: " + "/topic/17/update".matches("/topic/\\d+/update"));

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
            System.out.println("=== CREATE TOPIC ===");
            String title = req.getParameter("title");
            String description = req.getParameter("description");
            String parentIdParam = req.getParameter("parentId");
            String orderNumParam = req.getParameter("orderNum");
            String content = req.getParameter("content");

            if (title != null && !title.trim().isEmpty()) {
                Integer parentId = null;
                Integer orderNum = null;

                if (parentIdParam != null && !parentIdParam.isEmpty()){
                    parentId = Integer.parseInt(parentIdParam);
                }
                if (orderNumParam != null && !orderNumParam.isEmpty()){
                    orderNum = Integer.parseInt(orderNumParam);
                } else {
                    orderNum = 0;
                }

                service.createTopic(title, description, parentId, orderNum, content);
            }

            resp.setContentType("application/json");  // Возвращаем JSON
            resp.getWriter().write("{\"success\": true}");

            String redirectTo = req.getParameter("redirect");
            if ("content".equals(redirectTo)) {
                resp.sendRedirect(req.getContextPath() + "/topics/content");
            } else {
                resp.sendRedirect(req.getContextPath() + "/topics");
            }
        } else if (path.matches("/topic/\\d+/update")) {
            System.out.println("Update");
            String idParam = req.getParameter("id");
            if (idParam == null || idParam.trim().isEmpty()) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().write("{\"error\": \"Missing id\"}");
                return;
            }

            int id = Integer.parseInt(idParam);
            String title = req.getParameter("title");
            String description = req.getParameter("description");
            String content = req.getParameter("content");
            String parentIdParam = req.getParameter("parentId");
            String orderNumParam = req.getParameter("orderNum");

            // Находим существующую тему
            Topic topic = service.getById(id)
                    .orElseThrow(() -> new TopicNotFoundException(id));

            // Обновляем поля
            if (title != null && !title.trim().isEmpty()) {
                topic.setTitle(title);
            }
            if (description != null) {
                topic.setDescription(description);
            }
            if (content != null) {
                topic.setContent(content);
            }
            if (parentIdParam != null && !parentIdParam.isEmpty()) {
                topic.setParentId(Integer.parseInt(parentIdParam));
            }
            if (orderNumParam != null && !orderNumParam.isEmpty()) {
                topic.setOrderNum(Integer.parseInt(orderNumParam));
            }

            // Сохраняем (теперь у topic есть id, поэтому репозиторий вызовет UPDATE)
            service.updateTopic(topic);  // или просто com.onetarget.studyplatform.repository.save(topic)

            resp.setContentType("application/json");
            resp.getWriter().write("{\"success\": true}");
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
//                    Topic topic = com.onetarget.studyplatform.service.getById(topicId).orElse(null);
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
                    resp.setStatus(HttpServletResponse.SC_OK);
                    resp.getWriter().write("{\"success\": true}");
                } catch (Exception e) {
                    resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    resp.getWriter().write(e.getMessage());
                }

                return;
            }
        }

        resp.setStatus(HttpServletResponse.SC_OK);
    }
}
