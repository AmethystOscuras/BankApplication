package org.example;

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
}
