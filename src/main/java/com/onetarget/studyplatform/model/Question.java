// src/main/java/com.onetarget.studyplatform.model/Question.java
package com.onetarget.studyplatform.model;

import java.util.List;

public class Question {
    private Integer id;
    private Integer testId;
    private String type; // single_choice, multiple_choice, code_analysis, sequence, fill_gap
    private String difficulty; // basic, applied, analytical
    private String text;
    private String codeSnippet;
    private String explanation;
    private Integer points;
    private Integer orderNum;
    private String expectedAnswer; // Для fill_gap и sequence
    private List<AnswerOption> answerOptions;

    // Constructors, Getters, Setters
    public Question() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getTestId() { return testId; }
    public void setTestId(Integer testId) { this.testId = testId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public String getCodeSnippet() { return codeSnippet; }
    public void setCodeSnippet(String codeSnippet) { this.codeSnippet = codeSnippet; }

    public String getExplanation() { return explanation; }
    public void setExplanation(String explanation) { this.explanation = explanation; }

    public Integer getPoints() { return points; }
    public void setPoints(Integer points) { this.points = points; }

    public Integer getOrderNum() { return orderNum; }
    public void setOrderNum(Integer orderNum) { this.orderNum = orderNum; }

    public String getExpectedAnswer() { return expectedAnswer; }
    public void setExpectedAnswer(String expectedAnswer) { this.expectedAnswer = expectedAnswer; }

    public List<AnswerOption> getAnswerOptions() { return answerOptions; }
    public void setAnswerOptions(List<AnswerOption> answerOptions) { this.answerOptions = answerOptions; }

    @Override
    public String toString() {
        return "Question{" +
                "id=" + id +
                ", testId=" + testId +
                ", type='" + type + '\'' +
                ", difficulty='" + difficulty + '\'' +
                ", text='" + text + '\'' +
                ", codeSnippet='" + codeSnippet + '\'' +
                ", explanation='" + explanation + '\'' +
                ", points=" + points +
                ", orderNum=" + orderNum +
                ", expectedAnswer='" + expectedAnswer + '\'' +
                ", answerOptions=" + answerOptions +
                '}';
    }
}