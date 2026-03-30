package com.onetarget;

import exception.TopicNotFoundException;
import model.Topic;
import repository.InMemoryTopicRepository;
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
        StudyService service = new StudyServiceImpl(repository);
        service.createTopic("Java Stream API", "Изучить Stream API, лямбды, опциональные операции");
        service.createTopic("Spring Boot Basics", "Основы Spring Boot, Dependency Injection");
        service.createTopic("PostgreSQL", "Работа с PostgreSQL, JDBC");

        printProgressBar(service.getProgressPercentage());

        service.completeTopic(3);
        printProgressBar(service.getProgressPercentage());

        try{
            service.completeTopic(5);
        }
        catch (TopicNotFoundException e){
            System.err.println(e.getMessage());
        }
        System.out.println(repository.findAll());

        Topic topic1 = service.getAllTopics().get(0);
        topic1.markAsCompleted();
        System.out.println(repository.findAll());
        service.completeTopic(3);
        System.out.println(repository.findAll());
        System.out.println(service.getByTitle("Huy"));
    }
}