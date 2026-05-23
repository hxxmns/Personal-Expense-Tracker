module com.example.expensetracker {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.postgresql.jdbc;
    requires java.net.http;

    opens com.example.expensetracker to javafx.fxml;
    opens com.example.expensetracker.controllers to javafx.fxml;

    exports com.example.expensetracker;
}