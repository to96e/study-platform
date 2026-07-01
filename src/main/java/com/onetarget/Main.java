package com.onetarget;

import exception.DatabaseException;
import exception.SessionNotFoundException;
import exception.TopicNotFoundException;
import model.*;
import repository.*;
import service.StudyService;
import service.StudyServiceImpl;
import service.TestService;
import service.TestServiceImpl;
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
        TopicRepository topicRepository = new JdbcTopicRepository();
        StudySessionRepository sessionRepository = new JdbcStudySessionRepository();
        TestRepository testRepository = new JdbcTestRepository();
        StudyService service = new StudyServiceImpl(topicRepository, sessionRepository);
        TestService testService = new TestServiceImpl(testRepository);

        System.out.println(testService.getAllTests());

    }

}