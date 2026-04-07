package servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import repository.JdbcStudySessionRepository;
import repository.JdbcTopicRepository;
import repository.TopicRepository;
import service.StudyService;
import service.StudyServiceImpl;

import java.io.IOException;
import java.util.HashMap;

@WebServlet("/sessions/*")
public class SessionServlet extends HttpServlet {

    private StudyService service;
    private ObjectMapper mapper;

    @Override
    public void init() throws ServletException {
        service = new StudyServiceImpl(new JdbcTopicRepository(), new JdbcStudySessionRepository());
        mapper = new ObjectMapper();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getPathInfo();



    }


}
