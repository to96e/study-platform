package com.onetarget.studyplatform.model;

import java.time.LocalDateTime;
import java.util.List;

public class Topic {
    private Integer id;
    private String title;
    private String description;
    private boolean completed;
    private LocalDateTime completedAt;
    private Integer parentId;
    private String content;
    private Integer orderNum;
    private List<Topic> children;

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
//        if (description == null || description.trim().isEmpty()) {
//            throw new IllegalArgumentException("Description cannot be empty");
//        }
        this.title = title;
        this.description = description;
    }

    public Topic(String title, String description, Integer parentId, Integer orderNum, String content){
        if (title == null || title.trim().isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty");
        }
//        if (description == null || description.trim().isEmpty()) {
//            throw new IllegalArgumentException("Description cannot be empty");
//        }
        this.title = title;
        this.description = description;
        this.parentId = parentId;
        this.orderNum = orderNum;
        this.content = content;
    }

//    public Topic() {
//        this.children = new ArrayList<>();
//        this.orderNum = 0;
//        this.completed = false;
//    }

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

    public String getContent() {
        return content;
    }

    public Integer getOrderNum() {
        return orderNum;
    }

    public List<Topic> getChildren() {
        return children;
    }

    public Integer getParentId() {
        return parentId;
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

    public void setContent(String content) {
        this.content = content;
    }

    public void setOrderNum(Integer orderNum) {
        this.orderNum = orderNum;
    }

    public void setChildren(List<Topic> children) {
        this.children = children;
    }

    public void setParentId(Integer parentId) {
        this.parentId = parentId;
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
                "parentId= " + parentId + "; " +
                "orderNum= " + orderNum + "; " +
                "content= " + content + "; " +
                "}";
    }

    public static void main(String[] args) {
    }
}
