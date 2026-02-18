package com.github.vikthorvergara.langchain4j.scorer;

import com.github.vikthorvergara.langchain4j.common.Config;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

public class ScoringApplication {

    public static void main(String[] args) throws InterruptedException {
        String apiKey = Config.getOpenAiApiKey();

        ChatModel model = OpenAiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gpt-4o-mini")
                .build();

        ContentGenerator generator = AiServices.create(ContentGenerator.class, model);
        ContentJudge judge = AiServices.create(ContentJudge.class, model);

        System.out.println("=== Scenario 1: Customer Support Reply ===\n");
        runSupportScenario(generator, judge);

        System.out.println("\n=== Scenario 2: Text Summarization ===\n");
        runSummarizationScenario(generator, judge);
    }

    private static void runSupportScenario(ContentGenerator generator, ContentJudge judge) {
        String complaint = """
                I ordered a laptop from your store 3 weeks ago (Order #12345) and it still hasn't arrived.
                I paid for express shipping which was supposed to take 3-5 business days.
                When I called support last week, they said it was "being processed" but couldn't give me a tracking number.
                I need this laptop for work and I'm losing money every day without it.
                I want a full refund including shipping costs, or the laptop delivered by tomorrow.""";

        System.out.println("Customer complaint:");
        System.out.println(complaint);

        System.out.println("\nGenerating reply...\n");
        String reply = generator.generateEmailReply(complaint);
        System.out.println("Generated reply:");
        System.out.println(reply);

        System.out.println("\nJudging tone...");
        Verdict toneVerdict = judge.judgeTone(reply);
        System.out.println("Tone verdict: " + toneVerdict);

        System.out.println("\nJudging completeness...");
        Verdict completenessVerdict = judge.judgeCompleteness(complaint, reply);
        System.out.println("Completeness verdict: " + completenessVerdict);

        System.out.println("\nScoring quality...");
        QualityScore quality = judge.scoreQuality(reply);
        System.out.println("Quality score: " + quality);
    }

    private static void runSummarizationScenario(ContentGenerator generator, ContentJudge judge) {
        String article = """
                Artificial intelligence has transformed healthcare in numerous ways over the past decade.
                Machine learning algorithms can now detect certain cancers from medical images with accuracy
                rivaling that of experienced radiologists. Natural language processing helps doctors quickly
                review patient histories by summarizing lengthy medical records into concise reports.
                Predictive models identify patients at risk of developing chronic conditions, enabling
                preventive care interventions. Drug discovery timelines have been shortened from years to
                months using AI-driven molecular simulations. Remote patient monitoring powered by AI
                analyzes real-time data from wearable devices, alerting healthcare providers to anomalies.
                However, challenges remain including data privacy concerns, algorithmic bias in training
                datasets, regulatory hurdles for AI-based medical devices, and the need for healthcare
                professionals to understand and trust AI recommendations. Despite these challenges, the
                integration of AI in healthcare continues to accelerate, with global investment in
                health AI startups exceeding $15 billion annually.""";

        System.out.println("Original text:");
        System.out.println(article);

        System.out.println("\nGenerating summary...\n");
        String summary = generator.summarize(article);
        System.out.println("Generated summary:");
        System.out.println(summary);

        System.out.println("\nJudging completeness...");
        Verdict completenessVerdict = judge.judgeCompleteness(article, summary);
        System.out.println("Completeness verdict: " + completenessVerdict);

        System.out.println("\nScoring quality...");
        QualityScore quality = judge.scoreQuality(summary);
        System.out.println("Quality score: " + quality);
    }
}
