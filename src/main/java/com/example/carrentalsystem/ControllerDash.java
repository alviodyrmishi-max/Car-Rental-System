package com.example.carrentalsystem;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class ControllerDash {
    @FXML
    private Button logoutButton;
    public void openCars(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Car.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) logoutButton.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Cars");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void openCostumer(){
        try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("costumer.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) logoutButton.getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("Customer");
        stage.show();

    } catch (Exception e) {
        e.printStackTrace();
       }
    }

    public void openRentals(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("rent.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) logoutButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Rent");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public void logout(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("login.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) logoutButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Login");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
        }
    }


