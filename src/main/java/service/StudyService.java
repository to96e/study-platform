package service;

import model.Topic;

import java.util.List;
import java.util.Optional;

public interface StudyService {
    List<Topic> findAll();
    Optional<Topic> findByTitle(String title);
    Optional<Topic> findById(Integer id);
    Topic save(Topic topic);
    void deleteById(Integer id);

    Topic completeTopic(Integer id);

    int getTotalCount();
    int getCompletedCount();
    double getProgressPercentage();
}
