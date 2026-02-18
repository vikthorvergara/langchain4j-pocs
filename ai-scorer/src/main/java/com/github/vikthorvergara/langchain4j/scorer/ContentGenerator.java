package com.github.vikthorvergara.langchain4j.scorer;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

public interface ContentGenerator {

    @SystemMessage("You are a customer support agent. Write professional, empathetic, and helpful responses.")
    @UserMessage("Write a reply to this customer complaint: {{it}}")
    String generateEmailReply(String customerComplaint);

    @SystemMessage("You are a text summarizer. Produce concise summaries that capture all key points.")
    @UserMessage("Summarize the following text: {{it}}")
    String summarize(String text);
}
