package com.example.expensetracker.controllers;

import com.example.expensetracker.services.UserService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class loginController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    public void handleLogin() {

        String email = emailField.getText().trim();
        String password = passwordField.getText();

        if (email.isEmpty() || password.isEmpty()) {
            show("Error", "Fields cannot be empty");
            return;
        }

        boolean success = UserService.login(email, password);

        if (success) {

            show("Success", "Login successful");

            try {
                // IMPORTANT: make sure file is /views/expenses.fxml
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/views/expense.fxml")
                );

                if (loader.getLocation() == null) {
                    throw new RuntimeException("FXML not found: /views/expense.fxml");
                }

                Scene scene = new Scene(loader.load());

                Stage stage = (Stage) emailField.getScene().getWindow();
                stage.setScene(scene);
                stage.setTitle("Expenses");
                stage.show();

            } catch (Exception e) {
                e.printStackTrace();
                show("Error", "Failed to load expenses screen");
            }

        } else {
            show("Error", "Invalid credentials");
        }
    }

    @FXML
    public void handleRegister() {
        show("Info", "Registration not implemented yet");
    }

    private void show(String title, String msg) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}