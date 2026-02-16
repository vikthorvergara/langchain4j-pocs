package com.github.vikthorvergara.langchain4j.imageanalysis;

import dev.langchain4j.data.image.Image;
import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;

import java.net.URI;

public class ImageAnalyzer {

    private final ChatModel model;

    public ImageAnalyzer(ChatModel model) {
        this.model = model;
    }

    public String describe(String imageUrl) {
        UserMessage message = UserMessage.from(
                TextContent.from("Describe this image in detail. What do you see?"),
                imageContent(imageUrl)
        );
        ChatResponse response = model.chat(message);
        return response.aiMessage().text();
    }

    public String extractText(String imageUrl) {
        UserMessage message = UserMessage.from(
                TextContent.from("Extract all visible text from this image. Return only the text content, preserving the original layout as much as possible."),
                imageContent(imageUrl)
        );
        ChatResponse response = model.chat(message);
        return response.aiMessage().text();
    }

    public String compare(String imageUrl1, String imageUrl2) {
        UserMessage message = UserMessage.from(
                TextContent.from("Compare these two images. Describe the similarities and differences between them."),
                imageContent(imageUrl1),
                imageContent(imageUrl2)
        );
        ChatResponse response = model.chat(message);
        return response.aiMessage().text();
    }

    private static ImageContent imageContent(String url) {
        Image image = Image.builder()
                .url(URI.create(url))
                .mimeType("image/jpeg")
                .build();
        return ImageContent.from(image);
    }
}
