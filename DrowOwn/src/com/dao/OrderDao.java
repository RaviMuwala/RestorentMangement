package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.model.RestaurantOrder;

public class OrderDao {

    // Insert order with external connection
    public void insertOrder(Connection con, RestaurantOrder o) throws SQLException {
        String sql = "INSERT INTO orders (orderID, tableID, items, amount) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, o.getOrderId());
            ps.setInt(2, o.getTableId());
            ps.setString(3, o.getItems());  // items as String
            ps.setDouble(4, o.getAmount());
            ps.executeUpdate();
            System.out.println("Order inserted successfully: Order ID " + o.getOrderId());
        } catch (SQLException e) {
            System.err.println("Error inserting order: " + e.getMessage());
            throw e; // rethrow or handle as needed
        }
    }

    // Fetch order by ID with external connection
    public RestaurantOrder getOrderById(Connection con, int orderId) throws SQLException {
        String sql = "SELECT * FROM orders WHERE orderID = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    RestaurantOrder order = new RestaurantOrder(
                        rs.getInt("orderID"),
                        rs.getInt("tableID"),
                        rs.getString("items"),
                        rs.getDouble("amount")
                    );
                    System.out.println("Order retrieved: Order ID " + orderId);
                    return order;
                } else {
                    System.out.println("Order not found: Order ID " + orderId);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching order: " + e.getMessage());
            throw e;
        }
        return null;
    }
}