package service;

import exception.TopicNotFoundException;
import model.Topic;
import repository.InMemoryTopicRepository;
import repository.TopicRepository;

import java.util.List;
import java.util.Optional;

public class StudyServiceImpl{
    public final TopicRepository repository;

    public StudyServiceImpl(TopicRepository repository){
        this.repository = repository;
    }

    public Topic createTopic(Topic topic){
        Topic newtopic = new Topic();
        repository.save(newtopic);
        return newtopic;
    }

    public Topic completeTopic(Integer id){
        Topic topic = repository.findById(id)
                .orElseThrow(() -> new TopicNotFoundException(id));
        topic.markAsCompleted();
        return repository.save(topic);
    }


}
