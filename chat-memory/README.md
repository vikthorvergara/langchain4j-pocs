# Chat Memory

Conversational assistant with persistent memory backed by H2 database, exposed via REST API.

## Setup

1. Copy `src/main/resources/config.properties.template` to `config.properties`
2. Set your Gemini API key in `config.properties`

## Run

```bash
mvn exec:java
```

Server starts on http://localhost:8080

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /chat/{sessionId} | Send message, get response |
| GET | /sessions | List all sessions |
| GET | /sessions/{sessionId}/history | Get conversation history |
| DELETE | /sessions/{sessionId} | Clear session |

## Usage

```bash
curl -X POST http://localhost:8080/chat/user1 \
     -H 'Content-Type: application/json' \
     -d '{"message": "Hello, my name is Alice"}'

curl -X POST http://localhost:8080/chat/user1 \
     -H 'Content-Type: application/json' \
     -d '{"message": "What is my name?"}'

curl http://localhost:8080/sessions/user1/history
```

## Features

- Persistent chat history in H2 database
- Multiple concurrent sessions (virtual threads)
- Session isolation
- Automatic context window management (max 20 messages)
