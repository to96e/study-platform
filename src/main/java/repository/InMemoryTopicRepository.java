package repository;

import model.Topic;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryTopicRepository implements TopicRepository {
    private final Map<Integer, Topic> storage = new HashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    @Override
    public List<Topic> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<Topic> findByTitle(String title){
        return Optional.ofNullable(storage.get(title));
    }

    @Override
    public Optional<Topic> findById(Integer id){
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Topic save(Topic topic) {
        if (topic.getId() == null) {
            topic.setId(idGenerator);
        }
        storage.put(topic.getId(), topic);
        return topic;
    }

    @Override
    public void deleteById(Integer id) {
        storage.remove(id);
    }
}
