package model;

import java.time.LocalDateTime;
import java.util.List;

public class Test {
    private Integer id;
    private Integer topic_id;
    private String title;
    private String description;
    private Integer orderNum;
    private LocalDateTime createdAt;

    // Constructors
    public Test(){};

    // Getters
    public Integer getId(){
        return id;
    }

    public Integer getTopic_id() {
        return topic_id;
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

    // Setters
    public void setId(Integer id){
        this.id = id;
    }

    public void setTopic_id(Integer topic_id) {
        this.topic_id = topic_id;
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


    @Override
    public String toString(){
        return "Topic{" +
                "id= " + id + "; " +
                "title= " + title + "; " +
                "description= " + description + "; " +
                "orderNum= " + orderNum + "; " +
                "createdAt= " + createdAt + "; " +
                "}";
    }

    public static void main(String[] args) {
    }
}
