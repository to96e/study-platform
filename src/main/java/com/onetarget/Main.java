package com.onetarget;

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
        Topic dataType = new Topic("Примитивные типы данных джава", "Возможно нет необходимости учить, просто проверить знания", false);
        Topic syntaxis = new Topic("Синтаксис", "Пока на рандом добавил", false);
        repository.save(dataType);
        repository.save(syntaxis);
        printProgressBar(service.getProgressPercentage());
        service.completeTopic(1);
        printProgressBar(service.getProgressPercentage());
    }
}