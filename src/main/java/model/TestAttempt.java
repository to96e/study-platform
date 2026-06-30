// src/main/java/model/TestAttempt.java
package model;

import java.time.LocalDateTime;

public class TestAttempt {
    private Integer id;
    private Integer userId; // Пока можно использовать константу, например 1
    private Integer testId;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private Integer score;
    private String status; // 'in_progress', 'completed'

    // Constructors, Getters, Setters
    public TestAttempt() {}
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    // ... остальные геттеры и сеттеры


    @Override
    public String toString() {
        return "TestAttempt{" +
                "id=" + id +
                ", userId=" + userId +
                ", testId=" + testId +
                ", startedAt=" + startedAt +
                ", completedAt=" + completedAt +
                ", score=" + score +
                ", status='" + status + '\'' +
                '}';
    }
}