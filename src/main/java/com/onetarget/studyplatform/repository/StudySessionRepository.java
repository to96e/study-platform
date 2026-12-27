package com.onetarget.studyplatform.repository;

import com.onetarget.studyplatform.model.StudySession;

import java.util.List;
import java.util.Optional;

public interface StudySessionRepository {
    List<StudySession> findAll();
    Optional<StudySession> findById(Integer id);
    List<StudySession> findByTopicId(Integer topicId);
    StudySession save(StudySession studySession);
}
