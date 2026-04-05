package com.onetarget;

import exception.TopicNotFoundException;
import model.Topic;
import repository.*;
import service.StudyService;
import service.StudyServiceImpl;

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

        System.out.println(service.getAllTopics());
        System.out.println(service.getAllSessions());
    }
}