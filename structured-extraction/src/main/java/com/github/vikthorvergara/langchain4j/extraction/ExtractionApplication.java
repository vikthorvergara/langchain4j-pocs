package com.github.vikthorvergara.langchain4j.extraction;

import com.github.vikthorvergara.langchain4j.common.Config;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;

public class ExtractionApplication {

    public static void main(String[] args) {
        String apiKey = Config.getGeminiApiKey();

        ChatModel model = GoogleAiGeminiChatModel.builder()
            .apiKey(apiKey)
            .modelName("gemini-3-flash-preview")
            .build();

        Extractor extractor = AiServices.create(Extractor.class, model);

        System.out.println("=== Person Extraction ===\n");
        extractPersonSample(extractor);

        System.out.println("\n=== Invoice Extraction ===\n");
        extractInvoiceSample(extractor);

        System.out.println("\n=== Address Extraction ===\n");
        extractAddressSample(extractor);
    }

    private static void extractPersonSample(Extractor extractor) {
        String text = """
            Hi, my name is Vikthor Vergara. I'm a software engineer at VK,
            and I've been working here for 12 years. I'm 30 years old.
            You can reach me at vikthorvergara@email.com or call me at (011) 987 643 210.
            I live at 595 Market St #200, San Francisco, CA 94105, USA.
            """;

        System.out.println("Input text:");
        System.out.println(text);

        Person person = extractor.extractPerson(text);

        System.out.println("Extracted Person:");
        System.out.println("  Name: " + person.name());
        System.out.println("  Email: " + person.email());
        System.out.println("  Phone: " + person.phone());
        System.out.println("  Age: " + person.age());
        System.out.println("  Occupation: " + person.occupation());
        if (person.address() != null) {
            System.out.println("  Address:");
            System.out.println("    Street: " + person.address().street());
            System.out.println("    City: " + person.address().city());
            System.out.println("    State: " + person.address().state());
            System.out.println("    Postal Code: " + person.address().postalCode());
            System.out.println("    Country: " + person.address().country());
        }
    }

    private static void extractInvoiceSample(Extractor extractor) {
        String text = """
            INVOICE #INV-2026-0002
            Date: January 26, 2026

            From: VK Consult
            To: LoanSociety

            Items:
            - Engineering Service x 180 @ $50.00 = $9,000.00

            Subtotal: $9,000.00
            Tax (3%): $270.00
            Total Due: $9,270.00 USD
            """;

        System.out.println("Input text:");
        System.out.println(text);

        Invoice invoice = extractor.extractInvoice(text);

        System.out.println("Extracted Invoice:");
        System.out.println("  Invoice #: " + invoice.invoiceNumber());
        System.out.println("  Date: " + invoice.date());
        System.out.println("  Vendor: " + invoice.vendor());
        System.out.println("  Customer: " + invoice.customer());
        System.out.println("  Items:");
        if (invoice.items() != null) {
            for (var item : invoice.items()) {
                System.out.println("    - " + item.description() +
                    " x" + item.quantity() +
                    " @ $" + item.unitPrice() +
                    " = $" + item.lineTotal());
            }
        }
        System.out.println("  Subtotal: $" + invoice.subtotal());
        System.out.println("  Tax: $" + invoice.tax());
        System.out.println("  Total: $" + invoice.total() + " " + invoice.currency());
    }

    private static void extractAddressSample(Extractor extractor) {
        String text = """
            Please ship my order to the following location:
            300 Post St,
            San Francisco, CA 94108
            United States of America
            """;

        System.out.println("Input text:");
        System.out.println(text);

        Address address = extractor.extractAddress(text);

        System.out.println("Extracted Address:");
        System.out.println("  Street: " + address.street());
        System.out.println("  City: " + address.city());
        System.out.println("  State: " + address.state());
        System.out.println("  Postal Code: " + address.postalCode());
        System.out.println("  Country: " + address.country());
    }
}
