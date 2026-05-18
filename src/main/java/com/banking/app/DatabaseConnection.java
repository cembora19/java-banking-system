package com.banking.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = System.getenv().getOrDefault(
            "DB_URL",
            "jdbc:postgresql://localhost:5432/appdb");
    private static final String USER = System.getenv().getOrDefault("DB_USER", "postgres");

    public static Connection getConnection() {
        String password = System.getenv("DB_PASSWORD");
        if (password == null || password.isBlank()) {
            throw new IllegalStateException("DB_PASSWORD environment variable is required");
        }

        try {
            Connection connection = DriverManager.getConnection(URL, USER, password);

            System.out.println("Database baglantisi basarili!");
            return connection;

        } catch (SQLException e) {
            throw new IllegalStateException("Database connection failed", e);
        }
    }
}
