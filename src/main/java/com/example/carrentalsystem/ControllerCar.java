package com.example.carrentalsystem;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class ControllerCar {
    @FXML
    private Button backButton;
    @FXML
    private VBox carsContainer;

    public void initialize(){
        loadCars();
    }
    public void loadCars() {
        carsContainer.getChildren().clear();
        try {
            Connection conn = DataBase.getConnection();
            String sql = "SELECT id, brand, model, year, price_per_day, available, image FROM cars";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Car car = new Car(
                        rs.getInt("id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getInt("year"),
                        rs.getInt("price_per_day"),
                        rs.getBoolean("available"),
                        rs.getString("image")
                );
                createCarCard(car);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void createCarCard(Car car) {

        ImageView imageView = new ImageView(
                new Image(getClass().getResourceAsStream("/images/" + car.getImage()))
        );

        imageView.setFitWidth(250);
        imageView.setFitHeight(150);
        imageView.setPreserveRatio(true);

        Label title = new Label(car.getBrand() + " " + car.getModel());
        Label year = new Label("Year: " + car.getYear());
        Label price = new Label("Price: $" + car.getPricePerDay() + "/day");
        Label available = new Label("Available: " + (car.isAvailable() ? "Yes" : "No"));

        Button actionBtn = new Button();

        if (car.isAvailable()) {
            actionBtn.setText("Rent Car");
            actionBtn.setOnAction(e -> openRentForm(car));
        } else {
            actionBtn.setText("Not Available");
            actionBtn.setDisable(true);
        }

        VBox infoBox = new VBox(8, title, year, price, available, actionBtn);

        HBox content = new HBox(20, imageView, infoBox);

        // Kjo perdoret "ndan kutin per makin"
        VBox carBox = new VBox(content);

        carBox.setStyle(
                "-fx-background-color: rgba(255,255,255,0.08);" +
                        "-fx-padding: 15;" +
                        "-fx-spacing: 10;" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-radius: 15;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10,0,0,4);"
        );

        carsContainer.getChildren().add(carBox);
    }

    @FXML
    public void goBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Dashboard.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void openRentForm(Car car) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("CustomerForm.fxml"));
            Parent root = loader.load();

            CustomerFormController controller = loader.getController();
            controller.setCar(car);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    }




