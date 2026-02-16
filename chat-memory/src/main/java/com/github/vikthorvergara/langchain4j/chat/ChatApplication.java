package com.github.vikthorvergara.langchain4j.chat;

import com.github.vikthorvergara.langchain4j.common.Config;

public class ChatApplication {

    public static void main(String[] args) {
        String apiKey = Config.getOpenAiApiKey();
        int port = 8080;
        int maxMessages = 20;

        MessageRepository repository = new MessageRepository("./chat-db");
        ChatService chatService = new ChatService(apiKey, repository, maxMessages);
        ChatServer server = new ChatServer(chatService, port);

        System.out.println("Chat server running on http://localhost:" + port);
        System.out.println();
        System.out.println("Endpoints:");
        System.out.println("  POST /chat/{sessionId}              - Send message");
        System.out.println("  GET  /sessions                      - List all sessions");
        System.out.println("  GET  /sessions/{sessionId}/history  - Get chat history");
        System.out.println("  DELETE /sessions/{sessionId}        - Clear session");
        System.out.println();
        System.out.println("Usage:");
        System.out.println("  curl -X POST http://localhost:8080/chat/user1 \\");
        System.out.println("       -H 'Content-Type: application/json' \\");
        System.out.println("       -d '{\"message\": \"Hello!\"}'");

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            server.stop();
            repository.close();
        }));
    }
}
