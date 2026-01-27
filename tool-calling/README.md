# Tool-Calling Agent

AI agent that uses external tools to accomplish tasks.

## Setup

1. Copy `src/main/resources/config.properties.template` to `config.properties`
2. Set your Gemini API key in `config.properties`

## Run

```bash
mvn exec:java
```

## Available Tools

| Tool | Description |
|------|-------------|
| calculator | Evaluates math expressions |
| convertTemperature | Converts between Celsius and Fahrenheit |
| getWeather | Gets weather for a city (simulated) |
| search | Searches for information (simulated) |
| getCurrentDateTime | Returns current date and time |

## Usage

```
You: What is 15 * 7 + 3?
Assistant: 108

You: What's the weather in Tokyo?
Assistant: Weather in Tokyo: 22°C, Sunny

You: Convert 100F to Celsius
Assistant: 100°F = 37.78°C
```
