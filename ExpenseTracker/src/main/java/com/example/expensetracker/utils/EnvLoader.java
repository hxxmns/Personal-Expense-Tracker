package com.example.expensetracker.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class EnvLoader {

    private static final Map<String, String> env = new HashMap<>();

    static {
        try (BufferedReader reader = new BufferedReader(new FileReader(".env"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                line = line.trim();

                if (line.isEmpty() || line.startsWith("#")) continue;

                String[] parts = line.split("=", 2);

                if (parts.length == 2) {
                    env.put(parts[0].trim(), parts[1].trim());
                }
            }

            System.out.println("✅ .env loaded successfully");

        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to load .env file", e);
        }
    }

    public static String get(String key) {
        String value = env.get(key);

        if (value == null) {
            throw new RuntimeException("❌ Missing env variable: " + key);
        }

        return value;
    }
}
