package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.model.Settings;

public class SettingsDao {
    public Settings getSettings(Connection con) throws Exception {
        String sql = "SELECT * FROM Settings ORDER BY id LIMIT 1";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return new Settings(rs.getInt("id"), rs.getString("upi_id"), rs.getString("qr_code_link"));
            }
        }
        return null;
    }

    public void saveOrUpdate(Connection con, Settings s) throws Exception {
        Settings existing = getSettings(con);
        if (existing == null) {
            String sql = "INSERT INTO Settings (upi_id, qr_code_link) VALUES (?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, s.getUpiId());
                ps.setString(2, s.getQrCodeLink());
                ps.executeUpdate();
            }
        } else {
            String sql = "UPDATE Settings SET upi_id = ?, qr_code_link = ? WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, s.getUpiId());
                ps.setString(2, s.getQrCodeLink());
                ps.setInt(3, existing.getId());
                ps.executeUpdate();
            }
        }
    }
}
