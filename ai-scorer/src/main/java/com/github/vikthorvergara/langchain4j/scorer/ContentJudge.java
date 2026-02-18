package com.github.vikthorvergara.langchain4j.scorer;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

@SystemMessage("""
        You are a strict content quality judge. Evaluate the given content objectively.
        You must respond with exactly one of the allowed enum values, nothing else.""")
public interface ContentJudge {

    @UserMessage("Is the following text written in a professional and appropriate tone? Text: {{it}}")
    Verdict judgeTone(String content);

    @UserMessage("""
            Does the response address all key points from the original message?
            Original: {{original}}
            Response: {{response}}""")
    Verdict judgeCompleteness(@V("original") String original, @V("response") String response);

    @UserMessage("Rate the overall quality of the following content: {{it}}")
    QualityScore scoreQuality(String content);
}
