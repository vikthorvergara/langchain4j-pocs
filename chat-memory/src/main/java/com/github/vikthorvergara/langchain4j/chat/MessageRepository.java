package com.github.vikthorvergara.langchain4j.chat;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MessageRepository {

    private final Connection connection;

    public MessageRepository(String dbPath) {
        try {
            connection = DriverManager.getConnection("jdbc:h2:" + dbPath);
            initSchema();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to connect to database", e);
        }
    }

    private void initSchema() throws SQLException {
        try (Statement stmt = connection.createStatement()) {
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS messages (
                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                    session_id VARCHAR(255) NOT NULL,
                    message_type VARCHAR(50) NOT NULL,
                    content TEXT NOT NULL,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
                """);
            stmt.execute("CREATE INDEX IF NOT EXISTS idx_session ON messages(session_id)");
        }
    }

    public void save(String sessionId, ChatMessage message) {
        String type = switch (message) {
            case UserMessage _ -> "USER";
            case AiMessage _ -> "AI";
            case SystemMessage _ -> "SYSTEM";
            default -> "UNKNOWN";
        };

        String content = switch (message) {
            case UserMessage m -> m.singleText();
            case AiMessage m -> m.text();
            case SystemMessage m -> m.text();
            default -> message.toString();
        };

        try (PreparedStatement ps = connection.prepareStatement(
                "INSERT INTO messages (session_id, message_type, content) VALUES (?, ?, ?)")) {
            ps.setString(1, sessionId);
            ps.setString(2, type);
            ps.setString(3, content);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to save message", e);
        }
    }

    public List<ChatMessage> findBySessionId(String sessionId) {
        List<ChatMessage> messages = new ArrayList<>();
        try (PreparedStatement ps = connection.prepareStatement(
                "SELECT message_type, content FROM messages WHERE session_id = ? ORDER BY id")) {
            ps.setString(1, sessionId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String type = rs.getString("message_type");
                String content = rs.getString("content");
                ChatMessage msg = switch (type) {
                    case "USER" -> UserMessage.from(content);
                    case "AI" -> AiMessage.from(content);
                    case "SYSTEM" -> SystemMessage.from(content);
                    default -> null;
                };
                if (msg != null) {
                    messages.add(msg);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load messages", e);
        }
        return messages;
    }

    public void deleteBySessionId(String sessionId) {
        try (PreparedStatement ps = connection.prepareStatement(
                "DELETE FROM messages WHERE session_id = ?")) {
            ps.setString(1, sessionId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete messages", e);
        }
    }

    public List<String> listSessions() {
        List<String> sessions = new ArrayList<>();
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT DISTINCT session_id FROM messages ORDER BY session_id")) {
            while (rs.next()) {
                sessions.add(rs.getString("session_id"));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to list sessions", e);
        }
        return sessions;
    }

    public void close() {
        try {
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to close connection", e);
        }
    }
}
