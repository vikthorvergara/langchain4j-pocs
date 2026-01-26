# LangChain4j POCs

Java 25 POCs using LangChain4j v1.10.0

## Requirements

- Java 25
- Maven
- Gemini [API key](https://aistudio.google.com/api-keys)

## Modules

| Module | Description |
|---|---|
| [rag](rag/) | Question answering on provided PDF documents using RAG |
| [tool-calling](tool-calling/) | AI agent that uses external tools |

## Build All

```bash
mvn compile
```

## Run a POC

```bash
cd rag
cp src/main/resources/config.properties.template config.properties
# add your Gemini API key to config.properties
mvn exec:java
```
