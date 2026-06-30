// src/main/java/model/UserAnswer.java
package model;

import java.time.LocalDateTime;

public class UserAnswer {
    private Integer id;
    private Integer attemptId;
    private Integer questionId;
    private String userResponse; // В БД jsonb, но мы будем хранить строку для простоты (можно и объект)
    private boolean isCorrect;
    private String errorType;
    private LocalDateTime answeredAt;

    // Constructors, Getters, Setters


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