package com.example.expensetracker.services;

import com.example.expensetracker.utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserService {

    public static boolean login(String email, String password) {

        String sql = "SELECT password_hash FROM users WHERE email = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, email);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                String dbPassword = rs.getString("password_hash");

                return dbPassword.equals(password);
            }

            return false;

        } catch (Exception e) {
            throw new RuntimeException("Login failed", e);
        }
    }
}