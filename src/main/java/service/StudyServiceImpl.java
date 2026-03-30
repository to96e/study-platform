package service;

import exception.TopicNotFoundException;
import model.Topic;
import repository.InMemoryTopicRepository;
import repository.TopicRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudyServiceImpl implements StudyService{

    public final TopicRepository repository;

    public StudyServiceImpl(TopicRepository repository){
        this.repository = repository;
    }

    @Override
    public Topic createTopic(String title, String description){
        Topic topic = new Topic(title, description);
        repository.save(topic);
        return topic;
    }

    @Override
    public List<Topic> getAllTopics(){
        return new ArrayList<>(repository.findAll());
    }

    @Override
    public Optional<Topic> getByTitle(String title){
        return repository.findByTitle(title);
    }

    @Override
    public Optional<Topic> getdById(Integer id){
        return repository.findById(id);
    }

    @Override
    public void deleteTopic(Integer id){
        repository.deleteById(id);
    }

    @Override
    public Topic completeTopic(Integer id){
        Topic topic = repository.findById(id)
                .orElseThrow(() -> new TopicNotFoundException(id));
        if (topic.isCompleted()){
            System.out.println("Topic already is completed");
            return topic;
        }
        else {
            topic.markAsCompleted();
            return repository.save(topic);
        }

    }

    @Override
    public int getTotalCount(){
        return repository.findAll().size();
    }

    @Override
    public long getCompletedCount(){
        return repository.findAll().stream().filter(Topic::isCompleted).count();
    }

    @Override
    public double getProgressPercentage(){
        if (getTotalCount() == 0){
            return 0;
        }
        else {
            return (double) getCompletedCount() / getTotalCount() * 100;
        }
    }

}
