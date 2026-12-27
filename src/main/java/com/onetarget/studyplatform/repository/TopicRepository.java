package com.onetarget.studyplatform.repository;

import com.onetarget.studyplatform.model.Topic;

import java.util.List;
import java.util.Optional;

public interface TopicRepository {
    List<Topic> findAll();
    List<Topic> findChildren(Integer parentId);
    List<Topic> findAllOrderedForTree();
    Optional<Topic> findByTitle(String title);
    Optional<Topic> findById(Integer id);
    List<Topic> search(String query);
    Topic save(Topic topic);
    void deleteById(Integer id);
}
