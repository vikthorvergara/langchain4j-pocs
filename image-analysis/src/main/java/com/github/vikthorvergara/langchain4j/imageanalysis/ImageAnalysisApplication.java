package com.github.vikthorvergara.langchain4j.imageanalysis;

import com.github.vikthorvergara.langchain4j.common.Config;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

public class ImageAnalysisApplication {

    public static void main(String[] args) {
        String apiKey = Config.getOpenAiApiKey();

        ChatModel model = OpenAiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gpt-4o-mini")
                .build();

        ImageAnalyzer analyzer = new ImageAnalyzer(model);

        System.out.println("=== Scene Description ===\n");
        describeScene(analyzer);

        System.out.println("\n=== Text Extraction ===\n");
        extractText(analyzer);

        System.out.println("\n=== Image Comparison ===\n");
        compareImages(analyzer);
    }

    private static void describeScene(ImageAnalyzer analyzer) {
        String imageUrl = "https://images.unsplash.com/photo-1551103782-8ab07afd45c1?w=640";
        System.out.println("Image: Super Mario Video Game");
        System.out.println("URL: " + imageUrl);
        System.out.println();
        String description = analyzer.describe(imageUrl);
        System.out.println("Description:\n" + description);
    }

    private static void extractText(ImageAnalyzer analyzer) {
        String imageUrl = "https://images.unsplash.com/photo-1766083639745-719baa823781?w=640";
        System.out.println("Image: Rocky beach with sign");
        System.out.println("URL: " + imageUrl);
        System.out.println();
        String extracted = analyzer.extractText(imageUrl);
        System.out.println("Extracted text:\n" + extracted);
    }

    private static void compareImages(ImageAnalyzer analyzer) {
        String imageUrl1 = "https://images.unsplash.com/photo-1550745165-9bc0b252726f?w=640";
        String imageUrl2 = "https://images.unsplash.com/photo-1493711662062-fa541adb3fc8?w=640";
        System.out.println("Image 1: Retro Gaming Setup");
        System.out.println("URL: " + imageUrl1);
        System.out.println("Image 2: Gaming Controller");
        System.out.println("URL: " + imageUrl2);
        System.out.println();
        String comparison = analyzer.compare(imageUrl1, imageUrl2);
        System.out.println("Comparison:\n" + comparison);
    }
}
