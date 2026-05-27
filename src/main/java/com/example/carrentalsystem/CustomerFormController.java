package com.example.carrentalsystem;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerFormController {

    @FXML
    private TextField costumerEmail;

    @FXML
    private TextField costumerId;

    @FXML
    private TextField costumerName;

    @FXML
    private TextField costumerPhone;

    @FXML
    private DatePicker rentDate;

    @FXML
    private DatePicker returnDate;

    @FXML
    private Label messageLabel;

    private Car car;

    public void setCar(Car car) {
        this.car = car;
    }

    public void confirmRent() {
        Connection conn = null;
        try {
            // 1. Vertetimi
            if (costumerId.getText().isEmpty()
                    || costumerName.getText().isEmpty()
                    || costumerEmail.getText().isEmpty()
                    || costumerPhone.getText().isEmpty()
                    || rentDate.getValue() == null
                    || returnDate.getValue() == null) {

                messageLabel.setText(" Please fill all fields!");
                messageLabel.setStyle("-fx-text-fill: #ef4444; -fx-font-weight: bold; -fx-alignment-center;");
                return;
            }

            if (returnDate.getValue().isBefore(rentDate.getValue())) {

                messageLabel.setText(" Return date cannot be before rent date!");
                messageLabel.setStyle("-fx-text-fill: #ef4444; -fx-font-weight: bold; -fx-alignment-center;");
                return;
            }
            conn = DataBase.getConnection();
            conn.setAutoCommit(false);

            // 2. Shikojm nese eshte ber rent
            String checkSql = "SELECT id FROM rentals WHERE car_id = ? AND status = 'RENTED'";
            PreparedStatement checkPst = conn.prepareStatement(checkSql);
            checkPst.setInt(1, car.getId());
            ResultSet rs = checkPst.executeQuery();
            if (rs.next()) {
                messageLabel.setText(" Car is already rented!");
                messageLabel.setStyle("-fx-text-fill: #ef4444; -fx-font-weight: bold;");
                conn.rollback();
                return;
            }


            // 3. Fusim Costumers

            String sql = "INSERT INTO costumers (id, name, email, phone) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, costumerId.getText());
            pst.setString(2, costumerName.getText());
            pst.setString(3, costumerEmail.getText());
            pst.setString(4, costumerPhone.getText());

            pst.executeUpdate();


            // 4. Fusim makinen me qera

            String sql2 = "INSERT INTO rentals (customer_id, car_id, rent_date, return_date, status) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement pst2 = conn.prepareStatement(sql2);

            pst2.setString(1, costumerId.getText());
            pst2.setInt(2, car.getId());
            pst2.setDate(3, java.sql.Date.valueOf(rentDate.getValue()));
            pst2.setDate(4, java.sql.Date.valueOf(returnDate.getValue()));
            pst2.setString(5, "RENTED");

            pst2.executeUpdate();


            // 5. I bejm update makines

            String sql3 = "UPDATE cars SET available = false WHERE id = ?";
            PreparedStatement pst3 = conn.prepareStatement(sql3);
            pst3.setInt(1, car.getId());
            pst3.executeUpdate();


            // 6. Dorezimi

            conn.commit();

            // 7. mesazhi kur makina ruhet

            messageLabel.setText(" Car rented successfully!");
            messageLabel.setStyle("-fx-text-fill: #22c55e; -fx-font-weight: bold;");

            // close window after short delay (optional better UX)
            Stage stage = (Stage) costumerName.getScene().getWindow();
            stage.close();

        } catch (Exception e) {

            try {
                if (conn != null) conn.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            messageLabel.setText(" Error while renting car!");
            messageLabel.setStyle("-fx-text-fill: #ef4444; -fx-font-weight: bold;");

            e.printStackTrace();
        }
    }
}