package com.onetarget.studyplatform.model;

import java.time.LocalDateTime;

public class Test {
    private Integer id;
    private Integer topicId;
    private String title;
    private String description;
    private Integer orderNum;
    private LocalDateTime createdAt;
    private Boolean completed;

    // Constructors
    public Test(){};

    // Getters
    public Integer getId(){
        return id;
    }

    public Integer getTopicId() {
        return topicId;
    }

    public String getTitle(){
        return title;
    }

    public String getDescription(){
        return description;
    }

    public Integer getOrderNum() {
        return orderNum;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Boolean getCompleted() {
        return completed;
    }

    // Setters
    public void setId(Integer id){
        this.id = id;
    }

    public void setTopicId(Integer topicId) {
        this.topicId = topicId;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setOrderNum(Integer orderNum) {
        this.orderNum = orderNum;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return "Test{" +
                "id=" + id +
                ", topicId=" + topicId +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", orderNum=" + orderNum +
                ", createdAt=" + createdAt +
                ", completed=" + completed +
                '}';
    }

    public static void main(String[] args) {
    }
}
