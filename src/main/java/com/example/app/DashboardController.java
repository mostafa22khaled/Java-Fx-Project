package com.example.app;


import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import java.util.Timer;
import java.util.TimerTask;

public class DashboardController implements Initializable {


    @FXML private Button dashboardButton;
    @FXML private Button menuButton;
    @FXML private Button customerButton;
    @FXML private Button salesButton;
    @FXML private Button inventoryButton;
    @FXML private Button logoutButton;

    @FXML private Label timeLabel;
    @FXML private Label dateLabel;

    @FXML private Label salesLabel;
    @FXML private Label ordersLabel;
    @FXML private Label customersLabel;

    @FXML private Label userNameLabel;


    private String loggedInUsername;

    @FXML private AreaChart<String, Number> inventoryChart;
    @FXML private PieChart salesPieChart;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        styleButton(dashboardButton);
        styleButton(menuButton);
        styleButton(customerButton);
        styleButton(salesButton);
        styleButton(inventoryButton);
        styleButton(logoutButton);


        dashboardButton.setOnAction(e -> openDashboard());
        menuButton.setOnAction(e -> openMenu());
        customerButton.setOnAction(e -> openCustomer());
        salesButton.setOnAction(e -> openSales());
        inventoryButton.setOnAction(e -> openInventory());
        logoutButton.setOnAction(e -> logout());


        startClock();
        loadDashboardStats();
        loadCharts();

        userNameLabel.setText(CurrentUser.getUsername());
    }

    private void styleButton(Button button) {
        String defaultStyle = """
            -fx-background-color: #c2a488;
            -fx-text-fill: black;
            -fx-border-color: white;
            -fx-border-width: 2;
            -fx-background-radius: 15;
            -fx-border-radius: 15;
        """;

        String hoverStyle = """
            -fx-background-color: #d4b79a;
            -fx-text-fill: black;
            -fx-border-color: white;
            -fx-border-width: 2;
            -fx-background-radius: 15;
            -fx-border-radius: 15;
            -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 3);
        """;

        button.setStyle(defaultStyle);

        button.setOnMouseEntered(e -> button.setStyle(hoverStyle));
        button.setOnMouseExited(e -> button.setStyle(defaultStyle));
    }




    private void openDashboard() {
        //GO to dashboard
        try {
            Stage stage = (Stage) logoutButton.getScene().getWindow();
            Parent loginRoot = FXMLLoader.load(getClass().getResource("DashboardView.fxml"));
            Scene scene = new Scene(loginRoot);
            stage.setScene(scene);
            stage.setTitle("Login");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    private void openMenu() {
        //GO to Menu
    }




    private void openCustomer() {
        //GO to Customer
    }




    private void openSales() {
        //GO to sales
    }




    private void openInventory() {
        //GO to inventory
    }





    private void logout() {
        //GO to login page to sign in with different user
        try {
            Stage stage = (Stage) logoutButton.getScene().getWindow();
            Parent loginRoot = FXMLLoader.load(getClass().getResource("LoginView.fxml"));
            Scene scene = new Scene(loginRoot);
            stage.setScene(scene);
            stage.setTitle("Login");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }





    //time part
    private void startClock() {
        Timer timer = new Timer(true);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                Platform.runLater(() -> {
                    LocalDateTime now = LocalDateTime.now();
                    timeLabel.setText(now.format(DateTimeFormatter.ofPattern("hh:mm:ss a")).toUpperCase());
                    dateLabel.setText(now.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy")));
                });
            }
        }, 0, 1000);
    }



    private void loadDashboardStats() {
        salesLabel.setText("Rs. " + getTotalSales());
        ordersLabel.setText(String.valueOf(getOrdersCount()));
        customersLabel.setText(String.valueOf(getCustomersCount()));
    }

    private double getTotalSales() {
        //this is for try once our database created we will change it

        // String sql = "SELECT COALESCE(SUM(total_price),0) FROM sales";
//        try (var con = DBConnection.getConnection();
//             var st = con.createStatement();
//             var rs = st.executeQuery(sql)) {
//
//            if (rs.next())
//                return rs.getDouble(1);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
        return 0;
    }

    private int getOrdersCount() {

        //this is for try once our database created we will change it

//        String sql = "SELECT COUNT(*) FROM orders";
//        try (var con = DBConnection.getConnection();
//             var st = con.createStatement();
//             var rs = st.executeQuery(sql)) {
//
//            if (rs.next())
//                return rs.getInt(1);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
        return 0;
    }

    private int getCustomersCount() {

        //this is for try once our database created we will change it

//        String sql = "SELECT COUNT(*) FROM customers";
//        try (var con = DBConnection.getConnection();
//             var st = con.createStatement();
//             var rs = st.executeQuery(sql)) {
//
//            if (rs.next())
//                return rs.getInt(1);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
        return 0;
    }







    private void loadCharts() {
        loadInventoryChart();// Inventory Area Chart
        loadSalesPieChart();// Customer Sales Pie Chart
    }

    private void loadInventoryChart() {
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Inventory");

//        String sql = "SELECT month, value FROM inventory_table ORDER BY id ASC";
//        try (Connection con = DBConnection.getConnection();
//             Statement st = con.createStatement();
//             ResultSet rs = st.executeQuery(sql)) {
//
//            while (rs.next()) {
//                String month = rs.getString("month");
//                Number value = rs.getInt("value");
//                series.getData().add(new XYChart.Data<>(month, value));
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }

        inventoryChart.getData().add(series);
    }

    public void setUsername(String username) {
        this.loggedInUsername = username;
        userNameLabel.setText(username + "!");
    }


    private void loadSalesPieChart() {
        ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList();

//        String sql = "SELECT customer_name, sales_value FROM sales_table";
//        try (Connection con = DBConnection.getConnection();
//             Statement st = con.createStatement();
//             ResultSet rs = st.executeQuery(sql)) {
//
//            while (rs.next()) {
//                String name = rs.getString("customer_name");
//                Number value = rs.getInt("sales_value");
//                pieData.add(new PieChart.Data(name, value.doubleValue()));
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }

        salesPieChart.setData(pieData);
    }
}
