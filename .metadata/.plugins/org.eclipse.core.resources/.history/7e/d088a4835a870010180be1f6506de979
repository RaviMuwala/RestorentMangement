package com.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.model.Payment;

public class PaymentDao {

    public void savePayment(Connection con, Payment p) throws SQLException {
        String sql = "INSERT INTO Payment (orderId, mode, status) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getOrderId());
            ps.setString(2, p.getMode());
            ps.setString(3, p.getStatus());
            ps.executeUpdate();
        }
    }

    public Payment getPaymentByOrderId(Connection con, int orderId) throws SQLException {
        String sql = "SELECT * FROM Payment WHERE orderId = ? ORDER BY paymentId DESC LIMIT 1";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Payment(
                        rs.getInt("paymentId"),
                        rs.getInt("orderId"),
                        rs.getString("mode"),
                        rs.getString("status")
                    );
                }
            }
        }
        return null;
    }
}
