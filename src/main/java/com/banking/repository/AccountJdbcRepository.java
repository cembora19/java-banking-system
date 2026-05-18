package com.banking.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.banking.app.DatabaseConnection;

public class AccountJdbcRepository {
    public String addAccount(double balance, String userId) {

        String sql = "INSERT INTO accounts(balance, user_id) VALUES (?, ?) RETURNING id";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, balance);
            stmt.setObject(2, java.util.UUID.fromString(userId));

            var rs = stmt.executeQuery();

            if (rs.next()) {
                String accountId = rs.getString("id");

                System.out.println("Account olusturuldu: " + accountId);

                return accountId;
            }

        } catch (Exception e) {
            System.out.println("SQL Hatasi: " + e.getMessage());
        }

        return null;
    }
}