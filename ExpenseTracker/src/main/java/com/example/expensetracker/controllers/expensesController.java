package com.example.expensetracker.controllers;

import com.example.expensetracker.models.Expense;
import com.example.expensetracker.services.ExpenseService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class expensesController {

    @FXML
    private TextField expenseNameField;

    @FXML
    private TextField amountField;

    @FXML
    private TableView<Expense> expenseTable;

    @FXML
    private TableColumn<Expense, Integer> idColumn;

    @FXML
    private TableColumn<Expense, String> nameColumn;

    @FXML
    private TableColumn<Expense, Double> amountColumn;

    private final ObservableList<Expense> expenseList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        idColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject()
        );

        nameColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getName())
        );

        amountColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleDoubleProperty(data.getValue().getAmount()).asObject()
        );

        expenseTable.setItems(expenseList);

        refreshTable();
    }

    @FXML
    public void handleAddExpense() {

        String name = expenseNameField.getText().trim();
        String amountText = amountField.getText().trim();

        if (name.isEmpty() || amountText.isEmpty()) {
            show("Error", "Fields cannot be empty");
            return;
        }

        double amount;

        try {
            amount = Double.parseDouble(amountText);
        } catch (Exception e) {
            show("Error", "Invalid amount");
            return;
        }

        ExpenseService.addExpense(name, amount);

        expenseNameField.clear();
        amountField.clear();

        refreshTable();
    }

    private void refreshTable() {

        expenseList.setAll(ExpenseService.getAllExpenses());
    }

    private void show(String title, String msg) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}