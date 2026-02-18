# LangChain4j POCs

Java 25 POCs using LangChain4j v1.10.0

## Requirements

- Java 25
- Maven
- OpenAI [API key](https://platform.openai.com/api-keys)

## Modules

| Module | Description |
|---|---|
| [rag](rag/) | Question answering on provided PDF documents using RAG |
| [tool-calling](tool-calling/) | AI agent that uses external tools |
| [structured-extraction](structured-extraction/) | Extract structured data from unstructured text |
| [chat-memory](chat-memory/) | Conversational assistant with persistent H2 memory |
| [image-analysis](image-analysis/) | Multimodal image analysis using vision capabilities |
| [ai-scorer](ai-scorer/) | LLM-as-judge content scoring with enum classification |

## Build All

```bash
mvn clean install
```

## Run a POC

```bash
cp common/src/main/resources/config.properties.template common/src/main/resources/config.properties
# add your OpenAI API key to common/src/main/resources/config.properties
cd rag # or other POC
mvn exec:java
```
