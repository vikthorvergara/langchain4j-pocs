package com.github.vikthorvergara.langchain4j.toolcalling;

import dev.langchain4j.service.SystemMessage;

public interface Assistant {

    @SystemMessage("""
        You are a helpful assistant with access to tools.
        Use the available tools when needed to answer user questions.
        Always use the calculator tool for math operations.
        Always use the weather tool when asked about weather.
        Be concise in your responses.
        """)
    String chat(String userMessage);
}
