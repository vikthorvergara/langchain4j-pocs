# RAG PDF

Question answering on PDF documents using retrieval-augmented generation.

## Setup

1. Copy `src/main/resources/config.properties.template` to `config.properties`
2. Set your Gemini API key in `config.properties`
3. Add PDF files to the `documents/` folder

## Run

```bash
mvn exec:java
```

## Architecture

- **PdfIngester**: Parses PDFs and splits into 500-char chunks
- **RagService**: Embeds chunks locally (AllMiniLmL6V2), stores in memory, queries via Gemini
- **RagApplication**: Interactive CLI
