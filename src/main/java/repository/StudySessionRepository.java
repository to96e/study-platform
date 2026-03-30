package repository;

import model.StudySession;

import java.util.List;
import java.util.Optional;

public interface StudySessionRepository {
    List<StudySession> findAll();
    Optional<StudySession> findById(Integer id);;
    StudySession save(StudySession studySession);
}
