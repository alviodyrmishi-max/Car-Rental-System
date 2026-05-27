package com.example.carrentalsystem;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class RentController {
    @FXML
    private Button backButton;
    @FXML
    private TableView<Rental> rentalsTable;
    @FXML
    private TableColumn<Rental, Integer> colId;
    @FXML
    private TableColumn<Rental, String> colCustomer;
    @FXML
    private TableColumn<Rental, String> colCar;
    @FXML
    private TableColumn<Rental, String> colRentDate;
    @FXML
    private TableColumn<Rental, String> colReturnDate;
    @FXML
    private TableColumn<Rental, String> colStatus;


    @FXML
    public void initialize() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        colCar.setCellValueFactory(new PropertyValueFactory<>("carName"));
        colRentDate.setCellValueFactory(new PropertyValueFactory<>("rentDate"));
        colReturnDate.setCellValueFactory(new PropertyValueFactory<>("returnDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadData();
    }

    public void loadData() {

        ObservableList<Rental> list = FXCollections.observableArrayList();

        try {
            Connection conn = DataBase.getConnection();

            String sql = "SELECT " +
                    "r.id, " +
                    "r.car_id, " +
                    "c.name AS customer_name, " +
                    "CONCAT(ca.brand, ' ', ca.model) AS car_name, " +
                    "r.rent_date, " +
                    "r.return_date, " +
                    "r.status " +
                    "FROM rentals r " +
                    "JOIN costumers c ON r.customer_id = c.id " +
                    "JOIN cars ca ON r.car_id = ca.id";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                list.add(new Rental(
                        rs.getInt("id"),
                        rs.getInt("car_id"),
                        rs.getString("customer_name"),
                        rs.getString("car_name"),
                        rs.getString("rent_date"),
                        rs.getString("return_date"),
                        rs.getString("status")
                ));
            }

            rentalsTable.setItems(list);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void goBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Dashboard.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    public void markReturned() {

        Rental selectedRental = rentalsTable.getSelectionModel().getSelectedItem();
        if (selectedRental == null) {
            System.out.println("No rental selected");
            return;
        }
        try {
            Connection conn = DataBase.getConnection();
            // ndryshojm statusin e rentalit
            String rentalSql =
                    "UPDATE rentals SET status='Returned' WHERE id=?";
            PreparedStatement rentalPst =
                    conn.prepareStatement(rentalSql);
            rentalPst.setInt(1, selectedRental.getId());
            rentalPst.executeUpdate();
            // e bejm makinen te mundshme perseri
            String carSql =
                    "UPDATE cars SET available=true WHERE id=?";
            PreparedStatement carPst =
                    conn.prepareStatement(carSql);
            carPst.setInt(1, selectedRental.getCarId());
            carPst.executeUpdate();
            loadData();
            System.out.println("Rental returned successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    public void deleteRental() {

        Rental selectedRental = rentalsTable.getSelectionModel().getSelectedItem();
        if (selectedRental == null) {
            System.out.println("No rental selected");
            return;
        }
        try {
            Connection conn = DataBase.getConnection();
            String sql = "DELETE FROM rentals WHERE id=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, selectedRental.getId());
            pst.executeUpdate();
            loadData();
            System.out.println("Rental deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}