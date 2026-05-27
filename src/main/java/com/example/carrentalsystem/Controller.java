package com.example.carrentalsystem;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Controller {
    @FXML
    private Label messageLabel;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField usernameField;

    public void login(){
        String username = usernameField.getText();
        String password = passwordField.getText();

        if(username.isEmpty()||password.isEmpty()){
            messageLabel.setText("Please fill the fields!");
            return;
        }
        try {
            Connection conn = DataBase.getConnection();
            String sql = "SELECT * FROM admin WHERE username=? AND password=?";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1,username);
            stmt.setString(2,password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()){
                messageLabel.setText("Login successfull");
                FXMLLoader loader = new FXMLLoader(getClass().getResource("Dashboard.fxml")
                );

                Parent root = loader.load();
                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.show();

                Stage currentStage = (Stage) usernameField.getScene().getWindow();
                currentStage.close();

            }else {
                messageLabel.setText("Invalid username or password");
            }

        }catch (Exception e){
            e.printStackTrace();
            messageLabel.setText("DataBase error!");
        }

    }
}
