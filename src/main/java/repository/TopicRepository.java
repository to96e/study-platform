package repository;

import model.Topic;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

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
