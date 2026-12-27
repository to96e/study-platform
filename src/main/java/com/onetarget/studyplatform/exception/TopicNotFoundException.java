package com.onetarget.studyplatform.exception;

public class TopicNotFoundException extends RuntimeException{
    private final Integer topicId;

    public TopicNotFoundException(Integer topicId){
        super(String.format("Topic not found with id: %d", topicId));
        this.topicId = topicId;
    }
}
