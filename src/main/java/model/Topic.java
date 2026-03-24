package model;

import java.time.LocalDateTime;

public class Topic {
    private int id;
    private String title;
    private String description;
    private boolean completed;
    private LocalDateTime completedAt;

    public Topic(){
        this.title = "Unknown";
        this.description = "Unknown";
        this.completed = false;
    }

    public Topic(String title, String description, boolean completed){
        this.title = title;
        this.description = description;
        this.completed = completed;
    }

    // Getters
    public int getId(){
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
    public void setId(int id){
        if (id <= 0){
            throw new IllegalArgumentException("Invalid id");
        }
        this.id = id;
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
