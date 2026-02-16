package com.github.vikthorvergara.langchain4j.rag;

import com.github.vikthorvergara.langchain4j.common.Config;
import dev.langchain4j.data.segment.TextSegment;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class RagApplication {

    public static void main(String[] args) throws IOException {
        String apiKey = Config.getOpenAiApiKey();

        Path documentsDir = args.length > 0
            ? Path.of(args[0])
            : Path.of("documents");

        if (!documentsDir.toFile().exists()) {
            System.err.println("Documents directory not found: " + documentsDir);
            System.err.println("Create the directory and add PDF files to it.");
            System.exit(1);
        }

        System.out.println("Initializing RAG service...");
        RagService ragService = new RagService(apiKey);

        System.out.println("Ingesting PDFs from: " + documentsDir.toAbsolutePath());
        PdfIngester ingester = new PdfIngester();
        List<TextSegment> segments = ingester.ingestDirectory(documentsDir);

        if (segments.isEmpty()) {
            System.err.println("No PDF documents found in: " + documentsDir);
            System.exit(1);
        }

        ragService.indexSegments(segments);
        System.out.println("Ready. " + segments.size() + " segments indexed.\n");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("Question (or 'quit'): ");
                String question = scanner.nextLine().trim();

                if (question.equalsIgnoreCase("quit") || question.equalsIgnoreCase("exit")) {
                    break;
                }

                if (question.isEmpty()) {
                    continue;
                }

                System.out.println("\nSearching...\n");
                String answer = ragService.query(question);
                System.out.println("Answer: " + answer);
                System.out.println();
            }
        }

        System.out.println("Goodbye.");
    }
}
