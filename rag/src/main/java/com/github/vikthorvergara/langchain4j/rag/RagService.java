package com.github.vikthorvergara.langchain4j.rag;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.allminilml6v2.AllMiniLmL6V2EmbeddingModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.store.embedding.EmbeddingMatch;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;

import java.util.List;

public class RagService {

    private final EmbeddingModel embeddingModel;
    private final EmbeddingStore<TextSegment> embeddingStore;
    private final ChatModel chatModel;

    public RagService(String geminiApiKey) {
        this.embeddingModel = new AllMiniLmL6V2EmbeddingModel();
        this.embeddingStore = new InMemoryEmbeddingStore<>();
        this.chatModel = GoogleAiGeminiChatModel.builder()
            .apiKey(geminiApiKey)
            .modelName("gemini-3-flash-preview")
            .build();
    }

    public void indexSegments(List<TextSegment> segments) {
        System.out.println("Embedding " + segments.size() + " segments...");

        List<Embedding> embeddings = segments.stream()
            .map(segment -> embeddingModel.embed(segment.text()).content())
            .toList();

        embeddingStore.addAll(embeddings, segments);
        System.out.println("Indexing complete.");
    }

    public String query(String question) {
        return query(question, 5);
    }

    public String query(String question, int maxResults) {
        Embedding questionEmbedding = embeddingModel.embed(question).content();

        EmbeddingSearchRequest searchRequest = EmbeddingSearchRequest.builder()
            .queryEmbedding(questionEmbedding)
            .maxResults(maxResults)
            .minScore(0.5)
            .build();

        List<EmbeddingMatch<TextSegment>> matches = embeddingStore.search(searchRequest).matches();

        if (matches.isEmpty()) {
            return "No relevant information found in the documents.";
        }

        StringBuilder context = new StringBuilder();
        for (var match : matches) {
            TextSegment segment = match.embedded();
            context.append("--- Source: ")
                   .append(segment.metadata().getString("file_name"))
                   .append(" (chunk ")
                   .append(segment.metadata().getString("chunk_index"))
                   .append(") ---\n")
                   .append(segment.text())
                   .append("\n\n");
        }

        String prompt = """
            Based on the following context from PDF documents, answer the question.
            If the answer cannot be found in the context, say so.

            Context:
            %s

            Question: %s

            Answer:""".formatted(context.toString(), question);

        return chatModel.chat(prompt);
    }
}
