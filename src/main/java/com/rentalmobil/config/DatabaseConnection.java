package com.rentalmobil.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static DatabaseConnection instance;
    private Connection connection;
    
    // Sesuaikan URL, user, dan password dengan PostgreSQL kamu
    private final String url = "jdbc:postgresql://localhost:5432/db_rental_mobil";
    private final String user = "postgres";
    private final String password = "postgres";

    private DatabaseConnection() {
        try {
            this.connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}