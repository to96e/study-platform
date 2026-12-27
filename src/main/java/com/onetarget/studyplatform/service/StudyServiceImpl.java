package com.onetarget.studyplatform.service;

import com.onetarget.studyplatform.exception.TopicNotFoundException;
import com.onetarget.studyplatform.model.StudySession;
import com.onetarget.studyplatform.model.Topic;
import com.onetarget.studyplatform.repository.StudySessionRepository;
import com.onetarget.studyplatform.repository.TopicRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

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
    public Topic createTopic(String title, String description, Integer parentId, Integer orderNum, String content){
        Topic topic = new Topic(title, description, parentId, orderNum, content);
        repository.save(topic);
        return topic;
    }

    @Override
    public Topic updateTopic(Topic topic){
        if (topic.getId() == null) {
            throw new IllegalArgumentException("Cannot update topic without id");
        }
        System.out.println("Service upd");
        return repository.save(topic);
    }

    @Override
    public List<Topic> getAllTopics(){
        return new ArrayList<>(repository.findAll());
    }

    @Override
    public List<Topic> getTopicTree() {
        List<Topic> allTopics = repository.findAllOrderedForTree();
        return buildTree(allTopics);
    }

    private List<Topic> buildTree (List<Topic> flatList) {
        Map<Integer, Topic> topicMap = new HashMap<>();
        List<Topic> rootTopics = new ArrayList<Topic>();

        for (Topic topic : flatList) {
            topicMap.put(topic.getId(), topic);
            topic.setChildren(new ArrayList<>());
        }

        for (Topic topic : flatList) {
            Integer parentId = topic.getParentId();

            if (parentId == null){
                rootTopics.add(topic);
            } else {
                Topic parent = topicMap.get(parentId);
                if (parent != null) {
                    parent.getChildren().add(topic);
                } else {
                    rootTopics.add(topic);
                }
            }
        }
        return rootTopics;
    }

    @Override
    public List<Topic> getChildren(Integer parentId){
        return repository.findChildren(parentId);
    }

    @Override
    public Optional<Topic> getByTitle(String title){
        return repository.findByTitle(title);
    }

    @Override
    public Optional<Topic> getById(Integer id){
        return repository.findById(id);
    }

    @Override
    public List<Topic> searchTopics(String query) {
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return repository.search(query);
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
    public  List<StudySession> getSessionByTopic(Integer topicId){
        return sessionRepository.findByTopicId(topicId);
    }

    @Override
    public StudySession addStudySession(Integer topicId, String note){
        Topic topic = repository.findById(topicId)
                .orElseThrow(() -> new TopicNotFoundException(topicId));

        StudySession session = new StudySession(topicId, note);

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
