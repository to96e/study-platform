// src/main/java/com.onetarget.studyplatform.model/TestAttempt.java
package com.onetarget.studyplatform.model;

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

    public Integer getId() {
        return id;
    }

    public Integer getUserId() {
        return userId;
    }

    public Integer getTestId() {
        return testId;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public Integer getScore() {
        return score;
    }

    public String getStatus() {
        return status;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public void setTestId(Integer testId) {
        this.testId = testId;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public void setStatus(String status) {
        this.status = status;
    }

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