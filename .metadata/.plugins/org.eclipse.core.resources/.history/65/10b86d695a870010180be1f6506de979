package com.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.RestaurantOrder;

public class OrderDao {

    public void insertOrder(Connection con, RestaurantOrder o) throws SQLException {
        String sql = "INSERT INTO orders (orderID, tableID, items, amount) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, o.getOrderId());
            ps.setInt(2, o.getTableId());
            ps.setString(3, o.getItems());
            ps.setDouble(4, o.getAmount());
            ps.executeUpdate();
        }
    }

    public RestaurantOrder getOrderById(Connection con, int orderId) throws SQLException {
        String sql = "SELECT * FROM orders WHERE orderID = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new RestaurantOrder(
                        rs.getInt("orderID"),
                        rs.getInt("tableID"),
                        rs.getString("items"),
                        rs.getDouble("amount")
                    );
                }
            }
        }
        return null;
    }

    public List<RestaurantOrder> getAllOrders(Connection con) throws SQLException {
        List<RestaurantOrder> list = new ArrayList<>();
        String sql = "SELECT * FROM orders ORDER BY orderID";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new RestaurantOrder(
                    rs.getInt("orderID"),
                    rs.getInt("tableID"),
                    rs.getString("items"),
                    rs.getDouble("amount")
                ));
            }
        }
        return list;
    }
}
