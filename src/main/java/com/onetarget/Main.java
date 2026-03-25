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
        repository.save(topic1);
        System.out.println(repository.findAll());
        System.out.println(repository.findById(1));
        repository.deleteById(1);
        System.out.println(repository.findAll());
    }
}