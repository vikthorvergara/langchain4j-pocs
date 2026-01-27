package com.github.vikthorvergara.langchain4j.toolcalling;

import dev.langchain4j.agent.tool.Tool;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Tools {

    @Tool("Returns the current date and time")
    public String getCurrentDateTime() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    @Tool("Converts temperature between Celsius and Fahrenheit. Unit should be 'C' or 'F'")
    public String convertTemperature(double value, String fromUnit) {
        return switch (fromUnit.toUpperCase()) {
            case "C" -> String.format("%.2f°C = %.2f°F", value, (value * 9 / 5) + 32);
            case "F" -> String.format("%.2f°F = %.2f°C", value, (value - 32) * 5 / 9);
            default -> "Unknown unit. Use 'C' for Celsius or 'F' for Fahrenheit";
        };
    }

    @Tool("Gets the current weather for a city (simulated)")
    public String getWeather(String city) {
        int temp = (int) (Math.random() * 30) + 5;
        String[] conditions = {"Sunny", "Cloudy", "Rainy", "Partly cloudy", "Windy"};
        String condition = conditions[(int) (Math.random() * conditions.length)];
        return String.format("Weather in %s: %d°C, %s", city, temp, condition);
    }

    @Tool("Searches for information about a topic (simulated)")
    public String search(String query) {
        return String.format("Search results for '%s': This is simulated search data. In a real implementation, this would query a search API.", query);
    }
}
