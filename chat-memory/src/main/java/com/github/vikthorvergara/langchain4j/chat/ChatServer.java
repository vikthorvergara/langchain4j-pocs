package com.github.vikthorvergara.langchain4j.chat;

import tools.jackson.databind.ObjectMapper;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.UserMessage;
import io.javalin.Javalin;
import io.javalin.http.Context;

import java.util.List;
import java.util.Map;

public class ChatServer {

    private final ChatService chatService;
    private final Javalin app;
    private final ObjectMapper mapper = new ObjectMapper();

    public ChatServer(ChatService chatService, int port) {
        this.chatService = chatService;
        this.app = Javalin.create(config -> {
            config.showJavalinBanner = false;
        });

        setupRoutes();
        app.start(port);
    }

    private void setupRoutes() {
        app.post("/chat/{sessionId}", this::handleChat);
        app.get("/sessions", this::listSessions);
        app.get("/sessions/{sessionId}/history", this::getHistory);
        app.delete("/sessions/{sessionId}", this::clearSession);
    }

    private void handleChat(Context ctx) {
        String sessionId = ctx.pathParam("sessionId");
        String body = ctx.body();

        try {
            @SuppressWarnings("unchecked")
            Map<String, String> request = mapper.readValue(body, Map.class);
            String message = request.get("message");

            if (message == null || message.isBlank()) {
                ctx.status(400).json(Map.of("error", "message is required"));
                return;
            }

            String response = chatService.chat(sessionId, message);
            ctx.json(Map.of("response", response, "sessionId", sessionId));

        } catch (Exception e) {
            ctx.status(500).json(Map.of("error", e.getMessage()));
        }
    }

    private void listSessions(Context ctx) {
        ctx.json(Map.of("sessions", chatService.listSessions()));
    }

    private void getHistory(Context ctx) {
        String sessionId = ctx.pathParam("sessionId");
        List<ChatMessage> history = chatService.getHistory(sessionId);

        List<Map<String, String>> formatted = history.stream()
            .map(msg -> {
                String role = switch (msg) {
                    case UserMessage _ -> "user";
                    case AiMessage _ -> "assistant";
                    default -> "system";
                };
                String content = switch (msg) {
                    case UserMessage m -> m.singleText();
                    case AiMessage m -> m.text();
                    default -> msg.toString();
                };
                return Map.of("role", role, "content", content);
            })
            .toList();

        ctx.json(Map.of("sessionId", sessionId, "messages", formatted));
    }

    private void clearSession(Context ctx) {
        String sessionId = ctx.pathParam("sessionId");
        chatService.clearSession(sessionId);
        ctx.json(Map.of("status", "cleared", "sessionId", sessionId));
    }

    public void stop() {
        app.stop();
    }
}
