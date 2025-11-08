package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.model.Payment;

public class PaymentDao {
	   public void savePayment(Payment p) throws SQLException {
	        String sql = "INSERT INTO Payment (orderId, mode, status) VALUES (?, ?, ?)";
	        Connection con = ConnectionUtil.getConnection();
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, p.getOrderId());
	        ps.setString(2, p.getMode());
	        ps.setString(3, p.getStatus());
	        ps.executeUpdate();
	    }

	    public Payment getPaymentByOrderId(int orderId) throws Exception {
	        Connection con =ConnectionUtil.getConnection();
	        String sql = "SELECT * FROM Payment WHERE orderId = ?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, orderId);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            return new Payment(
	                rs.getInt("paymentId"),
	                rs.getInt("orderId"),
	                rs.getString("mode"),
	                rs.getString("status")
	            );
	        }
	        return null;
	    }
	}