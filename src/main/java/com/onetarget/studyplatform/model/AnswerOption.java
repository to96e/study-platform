// src/main/java/com.onetarget.studyplatform.model/AnswerOption.java
package com.onetarget.studyplatform.model;

public class AnswerOption {
    private Integer id;
    private Integer questionId;
    private String text;
    private boolean isCorrect;
    private String feedback;
    private String errorType;
    private String orderNum; // тип char(1), можно хранить как String

    // Constructors, Getters, Setters
    public AnswerOption() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getQuestionId() { return questionId; }
    public void setQuestionId(Integer questionId) { this.questionId = questionId; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public boolean isCorrect() { return isCorrect; }
    public void setCorrect(boolean correct) { isCorrect = correct; }

    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }

    public String getErrorType() { return errorType; }
    public void setErrorType(String errorType) { this.errorType = errorType; }

    public String getOrderNum() { return orderNum; }
    public void setOrderNum(String orderNum) { this.orderNum = orderNum; }

    @Override
    public String toString() {
        return "AnswerOption{" +
                "id=" + id +
                ", questionId=" + questionId +
                ", text='" + text + '\'' +
                ", isCorrect=" + isCorrect +
                ", feedback='" + feedback + '\'' +
                ", errorType='" + errorType + '\'' +
                ", orderNum='" + orderNum + '\'' +
                '}';
    }
}