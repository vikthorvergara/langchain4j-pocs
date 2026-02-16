package com.github.vikthorvergara.langchain4j.toolcalling;

import com.github.vikthorvergara.langchain4j.common.Config;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

import java.util.Scanner;

public class ToolCallingApplication {

    public static void main(String[] args) {
        String apiKey = Config.getOpenAiApiKey();

        System.out.println("Initializing tool-calling agent...");

        ChatModel model = OpenAiChatModel.builder()
            .apiKey(apiKey)
            .modelName("gpt-4o-mini")
            .build();

        Tools tools = new Tools();

        Assistant assistant = AiServices.builder(Assistant.class)
            .chatModel(model)
            .tools(tools)
            .build();

        System.out.println("Ready. Available tools: temperature converter, weather, search, datetime");
        System.out.println("Try: 'What's the weather in Tokyo?', 'Convert 100F to Celsius'\n");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("You: ");
                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("quit") || input.equalsIgnoreCase("exit")) {
                    break;
                }

                if (input.isEmpty()) {
                    continue;
                }

                String response = assistant.chat(input);
                System.out.println("Assistant: " + response);
                System.out.println();
            }
        }

        System.out.println("Goodbye.");
    }
}
