package model;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicInteger;

public class Topic {
    private static int counter = 0;
    private Integer id;
    private String title;
    private String description;
    private boolean completed;
    private LocalDateTime completedAt;

    // Constructors
    public Topic(){
        this.id = 0;
        this.title = "Unknown";
        this.description = "Unknown";
        this.completed = false;
        this.completedAt = LocalDateTime.now();
    }

    public Topic(String title, String description, boolean completed){
        this.id = ++counter;
        this.title = title;
        this.description = description;
        this.completed = completed;
        this.completedAt = LocalDateTime.now();
    }

    // Getters
    public Integer getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public String getDescription(){
        return description;
    }

    public boolean isCompleted(){
        return completed;
    }

    public LocalDateTime getCompletedAt(){
        return completedAt;
    }


    // Setters
    public void setId(AtomicInteger id){

    }

    public void setTitle(String title){
        if (title == null || title.trim().isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title;
    }

    public void setDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }
        this.description = description;
    }

    public static void main(String[] args) {
    }



}
