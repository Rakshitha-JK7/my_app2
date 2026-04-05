package com.sotpn.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class TokenRepository {

    public void saveToken(String tokenId, double value, String ownerPublicKey, String status, long expiryTime, long nonce) {
        String sql = """
            INSERT INTO tokens (token_id, value, owner_public_key, status, expiry_time, nonce)
            VALUES (?, ?, ?, ?, ?, ?)
            ON CONFLICT (token_id) DO UPDATE SET
            value = EXCLUDED.value,
            owner_public_key = EXCLUDED.owner_public_key,
            status = EXCLUDED.status,
            expiry_time = EXCLUDED.expiry_time,
            nonce = EXCLUDED.nonce;
        """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tokenId);
            ps.setDouble(2, value);
            ps.setString(3, ownerPublicKey);
            ps.setString(4, status);
            ps.setTimestamp(5, new java.sql.Timestamp(expiryTime));
            ps.setLong(6, nonce);

            ps.executeUpdate();
            System.out.println("✅ Token saved: " + tokenId);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<String> getActiveTokenIdsByOwner(String ownerPublicKey) {
        List<String> tokens = new ArrayList<>();
        String sql = "SELECT token_id FROM tokens WHERE owner_public_key = ? AND status = 'ACTIVE'";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ownerPublicKey);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    tokens.add(rs.getString("token_id"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tokens;
    }
}
