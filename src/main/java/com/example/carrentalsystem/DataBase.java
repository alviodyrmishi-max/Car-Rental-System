package com.example.carrentalsystem;

import java.sql.Connection;
import java.sql.DriverManager;

public class DataBase {

    private static final String URL =
            "jdbc:mysql://localhost:3307/Car_Rental";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {

        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(URL, USER, PASSWORD);



        } catch (Exception e) {
            e.printStackTrace();
        }

        return conn;
    }
}