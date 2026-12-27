package com.onetarget.studyplatform.exception;

public class SessionNotFoundException extends RuntimeException{
    private final Integer sessionId;

    public SessionNotFoundException(Integer sessionId){
        super(String.format("Session not found with id/topic id: %d", sessionId));
        this.sessionId = sessionId;
    }
}
