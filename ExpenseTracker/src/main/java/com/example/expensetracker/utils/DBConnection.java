package com.example.expensetracker.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {

            Class.forName("org.postgresql.Driver");

            String url = EnvLoader.get("DB_URL");
            String user = EnvLoader.get("DB_USER");
            String password = EnvLoader.get("DB_PASSWORD");

            Connection conn =
                    DriverManager.getConnection(url, user, password);

            System.out.println("Database connected!");

            return conn;

        } catch (Exception e) {

            throw new RuntimeException("Database connection failed", e);
        }
    }
}