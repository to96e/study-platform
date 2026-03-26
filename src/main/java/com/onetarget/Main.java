package com.onetarget;

import model.Topic;
import repository.InMemoryTopicRepository;
import repository.TopicRepository;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TopicRepository repository = new InMemoryTopicRepository();
        Topic topic1 = new Topic("Java Stream API", "Test", false);
        Topic kafka = new Topic("Kafka", "Test1", false);
        repository.save(topic1);
        repository.save(kafka);
        System.out.println(repository.findAll());
        System.out.println(repository.findByTitle("Kafka"));
        topic1.setTitle("Go");
        System.out.println(repository.findByTitle("Java Stream API"));
        repository.save(topic1);
        System.out.println(repository.findByTitle("Go"));
        repository.deleteById(1);
        System.out.println(repository.findById(1));
    }
}