package com.github.vikthorvergara.langchain4j.chat;

import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.memory.ChatMemory;

import java.util.ArrayList;
import java.util.List;

public class PersistentChatMemory implements ChatMemory {

    private final String sessionId;
    private final MessageRepository repository;
    private final List<ChatMessage> messages;
    private final int maxMessages;

    public PersistentChatMemory(String sessionId, MessageRepository repository, int maxMessages) {
        this.sessionId = sessionId;
        this.repository = repository;
        this.maxMessages = maxMessages;
        this.messages = new ArrayList<>(repository.findBySessionId(sessionId));
    }

    @Override
    public Object id() {
        return sessionId;
    }

    @Override
    public void add(ChatMessage message) {
        messages.add(message);
        repository.save(sessionId, message);
        evictIfNeeded();
    }

    @Override
    public List<ChatMessage> messages() {
        return new ArrayList<>(messages);
    }

    @Override
    public void clear() {
        messages.clear();
        repository.deleteBySessionId(sessionId);
    }

    private void evictIfNeeded() {
        while (messages.size() > maxMessages) {
            messages.removeFirst();
        }
    }
}
