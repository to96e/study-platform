package model;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicInteger;

public class Topic {
    private Integer id;
    private String title;
    private String description;
    private boolean completed;
    private LocalDateTime completedAt;

    // Constructors
    public Topic(){};

    public Topic(String title, String description, boolean completed){
        if (title == null || title.trim().isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }
        this.title = title;
        this.description = description;
        this.completed = completed;
        this.completedAt = null;
    }

    public Topic(String title, String description){
        if (title == null || title.trim().isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }
        this.title = title;
        this.description = description;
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
    public void setId(Integer id){
        this.id = id;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    // Another methods
    public void markAsCompleted(){
        this.completed = true;
        this.completedAt = LocalDateTime.now();
    }

    @Override
    public String toString(){
        return "Topic{" +
                "id= " + id + "; " +
                "title= " + title + "; " +
                "description= " + description + "; " +
                "completed= " + completed + "; " +
                "completedAt= " + completedAt + "; " +
                "}";
    }

    public static void main(String[] args) {
    }
}
