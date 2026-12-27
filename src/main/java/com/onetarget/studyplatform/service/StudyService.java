package com.onetarget.studyplatform.service;

import com.onetarget.studyplatform.model.StudySession;
import com.onetarget.studyplatform.model.Topic;

import java.util.List;
import java.util.Optional;

public interface StudyService {
    Topic createTopic(String title, String description);
    Topic createTopic(String title, String description, Integer parentId, Integer orderNum, String content);
    Topic updateTopic(Topic topic);
    List<Topic> getAllTopics();
    List<Topic> getTopicTree();
    List<Topic> getChildren(Integer parentId);
    Optional<Topic> getByTitle(String title);
    Optional<Topic> getById(Integer id);
    List<Topic> searchTopics(String query);
    void deleteTopic(Integer id);

    Topic completeTopic(Integer id);

    int getTotalCount();
    long getCompletedCount();
    double getProgressPercentage();


    // StudySession
    StudySession addStudySession(Integer topicId, String note);
    List<StudySession> getAllSessions();
    List<StudySession> getSessionByTopic(Integer topicId);

    int getStudyStreak();

}
