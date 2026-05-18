package com.banking.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import com.banking.app.DatabaseConnection;

@Repository
public class UserJdbcRepository {

    public String addUser(String name) throws SQLException {

        String sql = "INSERT INTO users(name) VALUES (?) RETURNING id";

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setString(1, name);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            return rs.getString("id");
        }

        throw new RuntimeException("User insert failed");
    }

    public void showAllUsers() {

        String sql = "SELECT * FROM users";

        try (
                Connection conn = DatabaseConnection.getConnection();

                PreparedStatement stmt = conn.prepareStatement(sql)) {

            var result = stmt.executeQuery();

            System.out.println("=== DATABASE USERS ===");

            while (result.next()) {

                System.out.println(
                        result.getString("id")
                                + " | " +
                                result.getString("name"));
            }

        } catch (SQLException e) {

            System.out.println(
                    "SQL Hatasi: " + e.getMessage());
        }
    }

    public String findUserById(String id) {

        String sql = "SELECT * FROM users WHERE id = CAST(? AS UUID)";

        try (
                Connection conn = DatabaseConnection.getConnection();

                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                String userName = rs.getString("name");

                return "User bulundu: " + userName;
            }

        } catch (SQLException e) {

            System.out.println(
                    "SQL Hatasi: " + e.getMessage());
        }

        return "User bulunamadi";
    }

    public void updateUserName(
            String id,
            String newName) {

        String sql = "UPDATE users SET name = ? WHERE id = ?";

        try (
                Connection conn = DatabaseConnection.getConnection();

                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newName);

            stmt.setObject(
                    2,
                    java.util.UUID.fromString(id));

            int rowsUpdated = stmt.executeUpdate();

            if (rowsUpdated > 0) {

                System.out.println(
                        "User guncellendi!");

            } else {

                System.out.println(
                        "User bulunamadi");
            }

        } catch (SQLException e) {

            System.out.println(
                    "SQL Hatasi: " + e.getMessage());
        }
    }

    public String deleteUser(String id) {

        String sql = "DELETE FROM users WHERE id = CAST(? AS UUID)";

        try (
                Connection conn = DatabaseConnection.getConnection();

                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, id);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                return "User silindi";
            }

        } catch (SQLException e) {

            System.out.println(
                    "SQL Hatasi: " + e.getMessage());
        }

        return "User bulunamadi";
    }
}