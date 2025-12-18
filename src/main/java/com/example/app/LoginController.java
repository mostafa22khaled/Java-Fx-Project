package com.example.app;


import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;

import javafx.stage.Stage;


//import java.sql.*;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;
    @FXML private Label timerLabel;

    // Regex patterns for input validation
    private final Pattern usernamePattern = Pattern.compile("^[a-zA-Z0-9]{4,20}$"); // letters & numbers, 4-20 chars
    private final Pattern passwordPattern = Pattern.compile("^(?=.*[0-9])(?=.*[!@#$%^&*])(?=.*[A-Z]).{6,20}$");
    // Password: starts with capital, contains number & special char, 6-20 chars

    @FXML
    private void initialize() {
        //Thread using

        // Start a background thread for timer
        Thread timerThread = new Thread(() -> {
            int[] seconds = {0};
            while (true) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                Platform.runLater(() -> {
                    seconds[0]++;
                    timerLabel.setText("Seconds since start: " + seconds[0]);
                });
            }
        });
        timerThread.setDaemon(true);
        timerThread.start();

        // Set action for login button
        loginButton.setOnAction(event -> handleLogin());
    }

    // Handle login process
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Error", "Please enter username and password.");
            return;
        }


        if (username.equals("admin") && password.equals("123")) {
            try {
                // المسار الصحيح هنا مهم جدًا
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/com/example/app/DashboardView.fxml")
                );
                Parent dashboardRoot = loader.load();

                // pass username to Dashboard
                DashboardController dashboardController = loader.getController();
                dashboardController.setUsername(username);

                // Open dashboard
                Stage stage = (Stage) loginButton.getScene().getWindow();
                Scene scene = new Scene(dashboardRoot);
                stage.setScene(scene);
                stage.setTitle("Dashboard");
                stage.setMaximized(true);
                stage.show();

            } catch (IOException e) {
                e.printStackTrace();
                showAlert(Alert.AlertType.ERROR, "Error", "Failed to load Dashboard.\n" + e.getMessage());
            }
        } else {
            showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid username or password.");
        }
    }


    // Show Alert messages
    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

