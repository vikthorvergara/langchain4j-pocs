package com.github.vikthorvergara.langchain4j.chat;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ChatService {

    private final MessageRepository repository;
    private final ChatModel model;
    private final Map<String, Assistant> assistants = new ConcurrentHashMap<>();
    private final int maxMessages;

    public ChatService(String apiKey, MessageRepository repository, int maxMessages) {
        this.repository = repository;
        this.maxMessages = maxMessages;
        this.model = GoogleAiGeminiChatModel.builder()
            .apiKey(apiKey)
            .modelName("gemini-3-flash-preview")
            .build();
    }

    public String chat(String sessionId, String userMessage) {
        Assistant assistant = assistants.computeIfAbsent(sessionId, this::createAssistant);
        return assistant.chat(userMessage);
    }

    public void clearSession(String sessionId) {
        Assistant assistant = assistants.remove(sessionId);
        if (assistant != null) {
            repository.deleteBySessionId(sessionId);
        }
    }

    public java.util.List<String> listSessions() {
        return repository.listSessions();
    }

    public java.util.List<dev.langchain4j.data.message.ChatMessage> getHistory(String sessionId) {
        return repository.findBySessionId(sessionId);
    }

    private Assistant createAssistant(String sessionId) {
        ChatMemory memory = new PersistentChatMemory(sessionId, repository, maxMessages);
        return AiServices.builder(Assistant.class)
            .chatModel(model)
            .chatMemory(memory)
            .build();
    }

    interface Assistant {
        @SystemMessage("You are a helpful assistant. Be concise but friendly.")
        String chat(String message);
    }
}
