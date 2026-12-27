package com.onetarget.studyplatform.repository;

import com.onetarget.studyplatform.exception.DatabaseException;
import com.onetarget.studyplatform.model.StudySession;
import com.onetarget.studyplatform.util.DatabaseConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcStudySessionRepository implements StudySessionRepository{

    private StudySession mapRow(ResultSet rs) throws SQLException {
        StudySession studySession = new StudySession();
        studySession.setId(rs.getInt("id"));
        studySession.setTopicId(rs.getInt("topic_id"));
        studySession.setNote(rs.getString("note"));
        studySession.setFilePath(rs.getString("file_path"));

        Timestamp studiedAt = rs.getTimestamp("studied_at");
        studySession.setStudiedAt(studiedAt != null ? studiedAt.toLocalDateTime() : null);

        return studySession;
    }

    @Override
    public List<StudySession> findAll() {
        String sql = "SELECT id, topic_id, note, file_path, studied_at FROM study_sessions ORDER BY id";

        try (Connection conn = DatabaseConnectionManager.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            List<StudySession> studySessions = new ArrayList<>();

            try (ResultSet rs = stmt.executeQuery()){
                while (rs.next()){
                    studySessions.add(mapRow(rs));
                }
                return studySessions;
            }

        } catch (SQLException e) {
            throw new DatabaseException("Failed to find all study sessions", e);
        }
    }

    @Override
    public Optional<StudySession> findById(Integer id){
        String sql = "SELECT id, topic_id, note, file_path, studied_at FROM study_sessions WHERE id = ?";

        try (Connection conn = DatabaseConnectionManager.getDataSource().getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()){
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new DatabaseException("Failed to find study session by id: " + id, e);
        }
    }

    @Override
    public List<StudySession> findByTopicId(Integer topicId){
        String sql = "SELECT id, topic_id, note, file_path, studied_at FROM study_sessions WHERE topic_id = ? ORDER BY studied_at DESC";

        try (Connection conn = DatabaseConnectionManager.getDataSource().getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            List<StudySession> sessions = new ArrayList<>();

            stmt.setInt(1, topicId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    sessions.add(mapRow(rs));
                }
            }

            return sessions;

        } catch (SQLException e) {
            throw new DatabaseException("Failed to find study sessions with topic id" + topicId, e);
        }
    }

    @Override
    public StudySession save(StudySession studySession){
        String sql = "INSERT INTO study_sessions (topic_id, note, file_path, studied_at)  VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnectionManager.getDataSource().getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

            stmt.setInt(1, studySession.getTopicId());
            stmt.setString(2, studySession.getNote());
            stmt.setString(3, studySession.getFilePath());
            stmt.setTimestamp(4, studySession.getStudiedAt() != null ? Timestamp.valueOf(studySession.getStudiedAt()) : null);

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0){
                throw new DatabaseException("Failed to insert study session, no rows affected", null);
            }
            return studySession;

        } catch (SQLException e) {
            throw new DatabaseException("Failed to save study session. ", e);
        }
    }
}
