package com.banking.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.banking.app.DatabaseConnection;

public class TransactionJdbcRepository {

    public void addTransaction(
            String type,
            double amount,
            String accountId) {

        String sql = """
                INSERT INTO transactions(type, amount, account_id)
                VALUES (?, ?, ?)
                """;

        try (
                Connection conn = DatabaseConnection.getConnection();

                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, type);
            stmt.setDouble(2, amount);
            stmt.setObject(3,
                    java.util.UUID.fromString(accountId));

            stmt.executeUpdate();

            System.out.println(
                    "Transaction kaydedildi: " + type);

        } catch (SQLException e) {

            System.out.println(
                    "SQL Hatasi: " + e.getMessage());
        }
    }
}