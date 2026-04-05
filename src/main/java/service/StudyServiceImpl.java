package service;

import exception.TopicNotFoundException;
import model.StudySession;
import model.Topic;
import repository.InMemoryTopicRepository;
import repository.StudySessionRepository;
import repository.TopicRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StudyServiceImpl implements StudyService{

    public final TopicRepository repository;
    public final StudySessionRepository sessionRepository;

    public StudyServiceImpl(TopicRepository repository, StudySessionRepository sessionRepository){
        this.repository = repository;
        this.sessionRepository = sessionRepository;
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


    // StudySession
    @Override
    public List<StudySession> getAllSessions(){
        return sessionRepository.findAll();
    }

    @Override
    public  Optional<StudySession> getSessionByTopic(Integer topicId){
        return sessionRepository.findByTopicId(topicId);
    }

    @Override
    public StudySession addStudySession(Integer topicId, String note){
        Topic topic = repository.findById(topicId)
                .orElseThrow(() -> new TopicNotFoundException(topicId));

        StudySession session = new StudySession(topicId, note);
        session.setStudiedAt(LocalDateTime.now());

        return sessionRepository.save(session);
    }

    @Override
    public int getStudyStreak(){
        LocalDate currentData = LocalDate.now();
        List<StudySession> allSessions = sessionRepository.findAll();
        int streak = 0;

        if (allSessions == null){
            return 0;
        }

        allSessions.sort((s1, s2) -> s2.getStudiedAt().compareTo(s1.getStudiedAt()));           // ИЗУЧИТЬ

        LocalDateTime lastSession = allSessions.get(0).getStudiedAt();
        if (lastSession.toLocalDate().equals(currentData)){
            streak += 1;
        }
        if (allSessions.size() == 1){
            return streak;
        }

        LocalDateTime current = lastSession;

        for(int i = 1; i < allSessions.size(); i++){
            LocalDateTime prev = allSessions.get(i).getStudiedAt();
            if (prev.toLocalDate().equals(current.toLocalDate().minusDays(1))){
                streak++;
                current = prev;
            }
            else {
                break;
            }
        }

        return streak;

    }

}
