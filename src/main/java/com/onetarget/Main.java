package com.onetarget;

import exception.DatabaseException;
import exception.SessionNotFoundException;
import exception.TopicNotFoundException;
import model.Topic;
import repository.*;
import service.StudyService;
import service.StudyServiceImpl;
import util.DatabaseConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static void printProgressBar(double percentage){
        int barlenth = 20;
        int filled = (int) (percentage / 100 * barlenth);
        System.out.print("[");
        for (int i = 0; i < barlenth; i++){
            if (i < filled){
                System.out.print("=");
            }
            else {
                System.out.print(" ");
            }
        }
        System.out.printf("] %.1f%%%n", percentage);
    }

    public static void main(String[] args) {
        TopicRepository repository = new JdbcTopicRepository();
        StudySessionRepository sessionRepository = new JdbcStudySessionRepository();
        StudyService service = new StudyServiceImpl(repository, sessionRepository);

        System.out.println(service.searchTopics("LinkedList"));

//        try {
//            Connection conn = DatabaseConnectionManager.getDataSource().getConnection();
//            Statement stmt = conn.createStatement();
//            stmt.executeQuery("TRUNCATE TABLE study_sessions, topics RESTART IDENTITY");
//            stmt.close();
//            conn.close();
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }

//        service.createTopic("Title1", "description2");
//        service.createTopic("Title2", "description2");
//        service.createTopic("Title3", "description2");
//
//        System.out.println(service.getAllTopics());
//        System.out.println(service.getAllSessions());
//
//        try {
//            service.addStudySession(99, "Test1");
//        } catch (TopicNotFoundException e) {
//            System.err.println(e.getMessage());
//        }
//
//        try {
//            System.out.println(service.getSessionByTopic(99));
//        } catch (SessionNotFoundException e) {
//            System.err.println(e.getMessage());
//        }
//
//        try {
//            service.addStudySession(13, "Test2");
//            System.out.println(service.getSessionByTopic(13));
//        } catch (TopicNotFoundException e) {
//            System.err.println(e.getMessage());
//        } catch (DatabaseException databaseException) {
//            System.err.println(databaseException.getMessage());
//        }
//
//        try {
//            service.completeTopic(15);
//        } catch (TopicNotFoundException e) {
//            System.err.println(e.getMessage());
//        }
//
//        System.out.println(service.getAllTopics());
//        System.out.println(service.getAllSessions());
    }

}