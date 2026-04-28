package org.example;

import javax.xml.transform.Result;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    String url = "jdbc:sqlite:db.sqlite";

    int createUser(String email, String password, String pin) {
        String query = "INSERT INTO users (email, password, pin, balance) VALUES (?, ?, ?, 0)";

        try {
            var conn = DriverManager.getConnection(url);
            var pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            pstmt.setString(1, email);
            pstmt.setString(2, password);
            pstmt.setString(3, pin);
            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            rs.next();
            int id = rs.getInt(1);
            conn.close();
            return id;
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return 0;
    }

    User getUserByEmail(String email) {
        String query = "SELECT * FROM users WHERE email = ?";
        try {
            var conn = DriverManager.getConnection(url);
            var pstmt = conn.prepareStatement(query);
            pstmt.setString(1, email);
            var rs = pstmt.executeQuery();
            User user = null;
            if (rs.next()) {
                user = new User(
                        rs.getInt("id"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getString("pin"),
                        rs.getDouble("balance")
                );
            }
            conn.close();
            return user;
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

    void updateBalance(User user, double amount) {
        String query = "UPDATE users SET balance = balance + ? WHERE id = ?";

        try {
            var conn = DriverManager.getConnection(url);
            var pstmt = conn.prepareStatement(query);

            pstmt.setDouble(1, amount);
            pstmt.setInt(2, user.id);
            pstmt.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    void logTransaction(User user, String type, double amount) {
        String query = "INSERT INTO transactions (user_id, type, amount) VALUES (?, ?, ?)";
        try {
            var conn = DriverManager.getConnection(url);
            var pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, user.id);
            pstmt.setString(2, type);
            pstmt.setDouble(3, amount);
            pstmt.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
}
