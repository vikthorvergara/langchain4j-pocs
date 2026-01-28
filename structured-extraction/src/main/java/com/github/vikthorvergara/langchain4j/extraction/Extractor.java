package com.github.vikthorvergara.langchain4j.extraction;

import dev.langchain4j.service.UserMessage;

public interface Extractor {

    @UserMessage("Extract person information from the following text: {{it}}")
    Person extractPerson(String text);

    @UserMessage("Extract invoice information from the following text: {{it}}")
    Invoice extractInvoice(String text);

    @UserMessage("Extract address information from the following text: {{it}}")
    Address extractAddress(String text);
}
