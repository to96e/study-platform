package service;

import model.StudySession;
import model.Topic;

import java.util.List;
import java.util.Optional;

public interface StudyService {
    Topic createTopic(String title, String description);
    List<Topic> getAllTopics();
    Optional<Topic> getByTitle(String title);
    Optional<Topic> getdById(Integer id);
    void deleteTopic(Integer id);

    Topic completeTopic(Integer id);

    int getTotalCount();
    long getCompletedCount();
    double getProgressPercentage();


    // StudySession
    StudySession addStudySession(Integer topicId, String note);
    List<StudySession> getAllSessions();
    Optional<StudySession> getSessionByTopic(Integer topicId);

    int getStudyStreak();

}
