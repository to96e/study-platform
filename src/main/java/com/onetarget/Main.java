package com.onetarget;

import exception.TopicNotFoundException;
import model.Topic;
import repository.InMemoryStudySessionRepository;
import repository.InMemoryTopicRepository;
import repository.StudySessionRepository;
import repository.TopicRepository;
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
        TopicRepository repository = new InMemoryTopicRepository();
        StudySessionRepository sessionRepository = new InMemoryStudySessionRepository();
        StudyService service = new StudyServiceImpl(repository, sessionRepository);

        service.createTopic("Java Stream API", "Изучить Stream API, лямбды, опциональные операции");
        service.createTopic("Spring Boot Basics", "Основы Spring Boot, Dependency Injection");

        service.addStudySession(1, "Что то поделали");

        try{
            service.addStudySession(2, "");
        }
        catch (IllegalArgumentException e){
            System.err.println("Error: " + e.getMessage());
        }

        try{
            service.addStudySession(5, "Bad id");
        }
        catch (TopicNotFoundException topicNotFoundException){
            System.err.println("Error:" + topicNotFoundException.getMessage());
        }

        System.out.println("Всего сессий: " + service.getAllSessions().size());
        System.out.println("Сессии по теме 1: " + service.getByTopic(1).size());
        System.out.println("Текущий стрик (дней подряд): " + service.getStudyStreak());

        System.out.println("\nПрогресс изучения тем:");
        printProgressBar(service.getProgressPercentage());

    }
}