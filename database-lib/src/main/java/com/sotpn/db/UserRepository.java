package com.sotpn.db;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserRepository {

    public void saveUser(String username, String publicKey, String pinHash) {
        String sql = "INSERT INTO users (username, public_key, pin_hash) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, publicKey);
            ps.setString(3, pinHash);

            ps.executeUpdate();
            System.out.println("✅ User saved");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
