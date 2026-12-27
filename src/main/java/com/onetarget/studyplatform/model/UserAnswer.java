// src/main/java/com.onetarget.studyplatform.model/UserAnswer.java
package com.onetarget.studyplatform.model;

import java.time.LocalDateTime;

public class UserAnswer {
    private Integer id;
    private Integer attemptId;
    private Integer questionId;
    private String userResponse; // В БД jsonb, но будет храниться строка для простоты (можно и объект)
    private boolean isCorrect;
    private String errorType;
    private LocalDateTime answeredAt;

    public UserAnswer() {
        this.answeredAt = LocalDateTime.now();
    };

    public Integer getId() {
        return id;
    }

    public Integer getAttemptId() {
        return attemptId;
    }

    public Integer getQuestionId() {
        return questionId;
    }

    public String getUserResponse() {
        return userResponse;
    }

    public boolean isCorrect() {
        return isCorrect;
    }

    public String getErrorType() {
        return errorType;
    }

    public LocalDateTime getAnsweredAt() {
        return answeredAt;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setAttemptId(Integer attemptId) {
        this.attemptId = attemptId;
    }

    public void setQuestionId(Integer questionId) {
        this.questionId = questionId;
    }

    public void setUserResponse(String userResponse) {
        this.userResponse = userResponse;
    }

    public void setCorrect(boolean correct) {
        isCorrect = correct;
    }

    public void setErrorType(String errorType) {
        this.errorType = errorType;
    }

    public void setAnsweredAt(LocalDateTime answeredAt) {
        this.answeredAt = answeredAt;
    }

    @Override
    public String toString() {
        return "UserAnswer{" +
                "id=" + id +
                ", attemptId=" + attemptId +
                ", questionId=" + questionId +
                ", userResponse='" + userResponse + '\'' +
                ", isCorrect=" + isCorrect +
                ", errorType='" + errorType + '\'' +
                ", answeredAt=" + answeredAt +
                '}';
    }
}