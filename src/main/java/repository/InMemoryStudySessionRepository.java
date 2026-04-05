package repository;

import model.StudySession;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class InMemoryStudySessionRepository implements StudySessionRepository{
    private final Map<Integer, StudySession> storage = new HashMap<>();                     // new HashMap<Integer, StudySession>()?
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    @Override
    public List<StudySession> findAll(){
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<StudySession> findById(Integer id){
        return  Optional.ofNullable(storage.get(id));
    }

    @Override
    public Optional<StudySession> findByTopicId(Integer topicId){
        return  Optional.ofNullable(storage.get(topicId));
    }

    @Override
    public StudySession save(StudySession studySession){
        if (studySession.getId() == null){
            studySession.setId(idGenerator.getAndIncrement());
        }
        storage.put(studySession.getId(), studySession);
        return  studySession;
    }

}
