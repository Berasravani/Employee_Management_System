
package com.ems.bootstrap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.ems.util.DBConnection;

public class AdminBootstrap {

    public static void main(String[] args) {

        String email = "admin@gmail.com";
        String password = "admin123";
        String role = "ADMIN";

        String checkSql =
                "SELECT user_id FROM users WHERE email=?";

        String insertSql = "INSERT INTO users "
                + "(email, password, role) "
                + "VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {

            try (PreparedStatement checkPs =
                    conn.prepareStatement(checkSql)) {

                checkPs.setString(1, email);

                try (ResultSet rs = checkPs.executeQuery()) {

                    if (rs.next()) {
                        System.out.println("Admin already exists!");
                        return;
                    }
                }
            }

            try (PreparedStatement ps =
                    conn.prepareStatement(insertSql)) {

                ps.setString(1, email);
                ps.setString(2, password);
                ps.setString(3, role);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Admin created successfully!");
                    System.out.println("Admin Email: " + email);
                    System.out.println("Admin Password: " + password);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
