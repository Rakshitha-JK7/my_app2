package com.sotpn.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DeviceRepository {

    public void saveDevice(int userId, String deviceId, String devicePublicKey) {
        String sql = "INSERT INTO devices (user_id, device_id, device_public_key) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, deviceId);
            ps.setString(3, devicePublicKey);

            ps.executeUpdate();
            System.out.println("✅ Device registered");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getDevicePublicKey(String deviceId) {
        String sql = "SELECT device_public_key FROM devices WHERE device_id = ? AND is_active = TRUE";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, deviceId);

            var rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("device_public_key");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        throw new RuntimeException("Device not found or inactive");
    }
}
