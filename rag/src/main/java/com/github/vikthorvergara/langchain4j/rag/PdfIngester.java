package com.github.vikthorvergara.langchain4j.rag;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentParser;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.parser.apache.pdfbox.ApachePdfBoxDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.segment.TextSegment;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class PdfIngester {

    private final DocumentParser parser;
    private final DocumentSplitter splitter;

    public PdfIngester() {
        this.parser = new ApachePdfBoxDocumentParser();
        this.splitter = DocumentSplitters.recursive(500, 50);
    }

    public List<TextSegment> ingestDirectory(Path directory) throws IOException {
        List<TextSegment> allSegments = new ArrayList<>();

        try (Stream<Path> paths = Files.walk(directory)) {
            paths.filter(Files::isRegularFile)
                 .filter(p -> p.toString().toLowerCase().endsWith(".pdf"))
                 .forEach(path -> allSegments.addAll(ingestFile(path)));
        }

        return allSegments;
    }

    public List<TextSegment> ingestFile(Path filePath) {
        try (var inputStream = Files.newInputStream(filePath)) {
            Document document = parser.parse(inputStream);
            document.metadata().put("file_name", filePath.getFileName().toString());
            document.metadata().put("file_path", filePath.toAbsolutePath().toString());

            List<TextSegment> segments = splitter.split(document);

            for (int i = 0; i < segments.size(); i++) {
                segments.get(i).metadata().put("chunk_index", String.valueOf(i));
                segments.get(i).metadata().put("total_chunks", String.valueOf(segments.size()));
            }

            System.out.println("Ingested: " + filePath.getFileName() + " (" + segments.size() + " chunks)");
            return segments;

        } catch (IOException e) {
            System.err.println("Failed to ingest: " + filePath + " - " + e.getMessage());
            return List.of();
        }
    }
}
