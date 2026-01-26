package com.github.vikthorvergara.langchain4j.common;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class Config {

    private static final Properties properties = new Properties();

    static {
        load();
    }

    private Config() {}

    private static void load() {
        Path externalConfig = Path.of("config.properties");
        if (Files.exists(externalConfig)) {
            try (InputStream is = Files.newInputStream(externalConfig)) {
                properties.load(is);
                return;
            } catch (IOException e) {
                throw new RuntimeException("Failed to load config.properties", e);
            }
        }

        try (InputStream is = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is != null) {
                properties.load(is);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties from classpath", e);
        }
    }

    public static String getGeminiApiKey() {
        String key = properties.getProperty("gemini.api.key");
        if (key == null || key.isBlank() || key.equals("your-key-here")) {
            System.err.println("gemini.api.key not configured in config.properties");
            System.err.println("Copy config.properties.template to config.properties and set your key");
            System.exit(1);
        }
        return key;
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }

    public static String get(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
}
