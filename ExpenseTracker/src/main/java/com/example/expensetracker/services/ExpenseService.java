package com.example.expensetracker.services;

import com.example.expensetracker.models.Expense;
import com.example.expensetracker.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseService {

    // ADD EXPENSE (INSERT INTO DB)
    public static void addExpense(String name, double amount) {

        String sql = "INSERT INTO expenses (name, amount) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setDouble(2, amount);

            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Failed to add expense", e);
        }
    }

    // GET ALL EXPENSES (FROM DB)
    public static List<Expense> getAllExpenses() {

        List<Expense> list = new ArrayList<>();

        String sql = "SELECT id, name, amount FROM expenses ORDER BY id DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                list.add(new Expense(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("amount")
                ));
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to load expenses", e);
        }

        return list;
    }
}