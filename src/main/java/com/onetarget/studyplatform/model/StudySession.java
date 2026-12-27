package com.onetarget.studyplatform.model;

import java.time.LocalDateTime;

public class StudySession {
    private Integer id;
    private Integer topicId;
    private String note;
    private String filePath;
    private LocalDateTime studiedAt;

    public StudySession(){};

    public StudySession(Integer topicId, String note){
        if (topicId == null){
            throw new IllegalArgumentException("Topic ID cannot be null");
        }
        if (note == null || note.trim().isEmpty()){
            throw new IllegalArgumentException("Note cannot be empty");
        }
        this.topicId = topicId;
        this.note = note;
        this.filePath = filePath;
        this.studiedAt = LocalDateTime.now();
    }


    // Getters
    public Integer getId(){
        return id;
    }

    public Integer getTopicId(){
        return topicId;
    }

    public String getNote() {
        return note;
    }

    public String getFilePath(){
        return filePath;
    }

    public LocalDateTime getStudiedAt(){
        return studiedAt;
    }


    // Setters
    public void setId(Integer id){
        this.id = id;
    }

    public void setTopicId(Integer topicId){
        this.topicId = topicId;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public void setStudiedAt(LocalDateTime studiedAt) {
        this.studiedAt = studiedAt;
    }

    @Override
    public String toString(){
        return "Session: {" +
                "id = " + id + "; " +
                "topicId = " + topicId + "; " +
                "note = '" + (note != null ? (note.substring(0, Math.min(note.length(), 30)) + "...'; ") : null) +
                "filePath = '" + filePath + "; " +
                "studiedAt = " + studiedAt + "; " +
                "}";
    }
}


