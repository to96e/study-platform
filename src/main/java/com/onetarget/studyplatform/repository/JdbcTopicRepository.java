package com.onetarget.studyplatform.repository;

import com.onetarget.studyplatform.exception.DatabaseException;
import com.onetarget.studyplatform.model.Topic;
import com.onetarget.studyplatform.util.DatabaseConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcTopicRepository implements TopicRepository{

    private Topic mapRow(ResultSet rs) throws SQLException{
        Topic topic = new Topic();
        topic.setId(rs.getInt("id"));
        topic.setTitle(rs.getString("title"));
        topic.setDescription(rs.getString("description"));
        topic.setCompleted(rs.getBoolean("completed"));
        topic.setContent(rs.getString("content"));
        topic.setOrderNum(rs.getInt("order_num"));

        int parentId = rs.getInt("parent_id");
        if (rs.wasNull()){
            topic.setParentId(null);
        } else {
            topic.setParentId(parentId);
        }

        Timestamp completedAt = rs.getTimestamp("completed_at");
        topic.setCompletedAt(completedAt != null ? completedAt.toLocalDateTime() : null);

        return topic;
    }

    @Override
    public List<Topic> findAll() {
        String sql = "SELECT id, title, description, completed, completed_at, content, parent_id, order_num FROM topics ORDER BY id";

        try (Connection conn = DatabaseConnectionManager.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            List<Topic> topics = new ArrayList<>();

            try (ResultSet rs = stmt.executeQuery()){
                while (rs.next()) {
                    topics.add(mapRow(rs));
                }
                return topics;
            }

        } catch (SQLException e) {
            throw new DatabaseException("Failed to find all topics", e);
        }
    }

    @Override
    public Optional<Topic> findById(Integer id) {
        String sql = "SELECT id, title, description, completed, completed_at, content, parent_id, order_num FROM topics WHERE id = ?";

        try (Connection conn = DatabaseConnectionManager.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new DatabaseException("Failled to find topic by id: " + id, e);
        }
    }

    @Override
    public Optional<Topic> findByTitle(String title) {
        String sql = "SELECT id, title, description, completed, completed_at, content, parent_id, order_num FROM topics WHERE title = ?";

        try (Connection conn = DatabaseConnectionManager.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, title);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    return Optional.of(mapRow(rs));
                }
                return Optional.empty();
            }


        } catch (SQLException e) {
            throw new DatabaseException("Failled to find topic by title: " + title, e);
        }
    }

    @Override
    public List<Topic> findChildren(Integer parentId){
        String sql = "SELECT id, title, description, completed, completed_at, content, parent_id, order_num " +
                "FROM topics WHERE parent_id = ? ORDER BY order_num, id";  // Исправлено

        try (Connection conn = DatabaseConnectionManager.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, parentId);
            List<Topic> topics = new ArrayList<>();

            try (ResultSet rs = stmt.executeQuery()){
                while (rs.next()) {
                    topics.add(mapRow(rs));
                }
                return topics;
            }

        } catch (SQLException e) {
            throw new DatabaseException("Failed to find children for parent: " + parentId, e);
        }
    }

    public List<Topic> findAllOrderedForTree() {
        String sql = "SELECT id, title, description, completed, completed_at, content, parent_id, order_num " +
                "FROM topics ORDER BY COALESCE(parent_id, 0), order_num, id";

        try (Connection conn = DatabaseConnectionManager.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            List<Topic> topics = new ArrayList<>();

            try (ResultSet rs = stmt.executeQuery()){
                while (rs.next()) {
                    topics.add(mapRow(rs));
                }
                return topics;
            }

        } catch (SQLException e) {
            throw new DatabaseException("Failed to find all topics for tree", e);
        }
    }

    @Override
    public List<Topic> search(String query) {
        // Экранируем символы %, _ и \ для LIKE
        String escaped = query.replace("\\", "\\\\")
                .replace("%", "\\%")
                .replace("_", "\\_");
        String pattern = "%" + escaped + "%";

        String sql = "SELECT id, title, description, completed, completed_at, content, parent_id, order_num " +
                "FROM topics " +
                "WHERE title ILIKE ? OR description ILIKE ? OR content ILIKE ? " +
                "ORDER BY title";

        try (Connection conn = DatabaseConnectionManager.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pattern);
            stmt.setString(2, pattern);
            stmt.setString(3, pattern);

            ResultSet rs = stmt.executeQuery();
            List<Topic> topics = new ArrayList<>();
            while (rs.next()) {
                topics.add(mapRow(rs));
            }
            return topics;
        } catch (SQLException e) {
            throw new DatabaseException("Search failed for query: " + query, e);
        }
    }

    @Override
    public Topic save(Topic topic) {
        if (topic.getId() == null){
            System.out.println("Calling INSERT");
            return insert(topic);
        } else {
            System.out.println("Calling UPDATE");
            return update(topic);
        }
    }

    private Topic insert(Topic topic){

        System.out.println("=== INSERT ===");
        System.out.println("Title: " + topic.getTitle());
        System.out.println("ParentId: " + topic.getParentId());
        System.out.println("OrderNum: " + topic.getOrderNum());

        String sql = "INSERT INTO topics (title, description, completed, completed_at, content, parent_id, order_num) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnectionManager.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, topic.getTitle());
            stmt.setString(2, topic.getDescription());
            stmt.setBoolean(3, topic.isCompleted());
            stmt.setTimestamp(4, topic.getCompletedAt() != null ? Timestamp.valueOf(topic.getCompletedAt())
                    : null);
            stmt.setString(5, topic.getContent());

            Integer parentId = topic.getParentId();
            if (parentId != null) {
                stmt.setInt(6, parentId);
            } else {
                stmt.setNull(6, Types.INTEGER);
            }

            Integer orderNum = topic.getOrderNum();
            if (orderNum != null) {
                stmt.setInt(7, orderNum);
            } else {
                stmt.setNull(7, Types.INTEGER);
            }

            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()){
                if (generatedKeys.next()){
                    topic.setId(generatedKeys.getInt(1));
                }
                return topic;
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failled to insert topic", e);
        }
    }

    private Topic update(Topic topic){
        String sql = "UPDATE topics SET title = ?, description = ?, completed = ?, completed_at = ?, content = ?, parent_id = ?, order_num = ? WHERE id = ?";

        try (Connection conn = DatabaseConnectionManager.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, topic.getTitle());
            stmt.setString(2, topic.getDescription());
            stmt.setBoolean(3, topic.isCompleted());
            stmt.setTimestamp(4, topic.getCompletedAt() != null ? Timestamp.valueOf(topic.getCompletedAt())
                    : null);
            stmt.setString(5, topic.getContent());

            Integer parentId = topic.getParentId();
            if (parentId != null) {
                stmt.setInt(6, parentId);
            } else {
                stmt.setNull(6, Types.INTEGER);
            }

            Integer orderNum = topic.getOrderNum();
            if (orderNum != null) {
                stmt.setInt(7, orderNum);
            } else {
                stmt.setNull(7, Types.INTEGER);
            }

            stmt.setInt(8, topic.getId());

            stmt.executeUpdate();
            return topic;

        } catch (SQLException e) {
            throw new DatabaseException("Failled to update topic", e);
        }
    }

    @Override
    public void deleteById(Integer id){
        String sql = "DELETE FROM topics WHERE id = ?";

        try (Connection conn = DatabaseConnectionManager.getDataSource().getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to delete topic with id: " + id, e);
        }
    }
}
