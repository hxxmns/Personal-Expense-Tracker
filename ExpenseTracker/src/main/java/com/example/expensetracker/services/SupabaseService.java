package com.example.expensetracker.services;

import com.example.expensetracker.utils.EnvLoader;

import java.net.http.HttpClient;

public class SupabaseService {

    private static final String URL = EnvLoader.get("SUPABASE_URL");
    private static final String KEY = EnvLoader.get("SUPABASE_KEY");

    private static final HttpClient client = HttpClient.newHttpClient();

    public static String getUrl() {
        return URL;
    }

    public static String getKey() {
        return KEY;
    }
}