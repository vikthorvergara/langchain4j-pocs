# Structured Data Extraction

Extracts structured data from unstructured text using LLM.

## Setup

1. Copy `src/main/resources/config.properties.template` to `config.properties`
2. Set your Gemini API key in `config.properties`

## Run

```bash
mvn exec:java
```

## Extraction Types

| Type | Fields |
|------|--------|
| Person | name, email, phone, address, age, occupation |
| Address | street, city, state, postalCode, country |
| Invoice | invoiceNumber, date, vendor, customer, items, subtotal, tax, total, currency |
| InvoiceItem | description, quantity, unitPrice, lineTotal |

## How It Works

Uses LangChain4j's `AiServices` with Java records annotated with `@Description` to guide the LLM on expected output structure. The LLM parses unstructured text and returns strongly-typed Java objects.
