package com.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.model.Order;
import com.model.OrderItem;
import com.model.RestaurantOrder;
import com.model.Dish;

public class OrderDao {

    // Create order + its items, return generated orderID
    public int createOrder(Connection con, Order order) throws SQLException {
        String sql = "INSERT INTO orders (tableID, total) VALUES (?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, order.getTableID());
            ps.setDouble(2, order.getTotal());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int oid = keys.getInt(1);
                    // insert items
                    if (order.getItems() != null && !order.getItems().isEmpty()) {
                        String itemSql = "INSERT INTO OrderItems (orderId, dishId, quantity, unitPrice) VALUES (?, ?, ?, ?)";
                        try (PreparedStatement ips = con.prepareStatement(itemSql)) {
                            for (OrderItem it : order.getItems()) {
                                ips.setInt(1, oid);
                                ips.setInt(2, it.getDishId());
                                ips.setInt(3, it.getQuantity());
                                ips.setDouble(4, it.getUnitPrice());
                                ips.addBatch();
                            }
                            ips.executeBatch();
                        }
                    }
                    return oid;
                }
            }
        }
        throw new SQLException("Failed to create order");
    }

    public Order getOrderById(Connection con, int orderId) throws SQLException {
        String sql = "SELECT * FROM orders WHERE orderID = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Order o = new Order();
                    o.setOrderID(rs.getInt("orderID"));
                    o.setTableID(rs.getInt("tableID"));
                    o.setTotal(rs.getDouble("total"));
                    o.setOrderDate(rs.getTimestamp("orderDate"));
                    o.setItems(getItemsByOrderId(con, orderId));
                    return o;
                }
            }
        }
        return null;
    }

    public List<RestaurantOrder> getAllOrders(Connection con) throws SQLException {
        List<RestaurantOrder> list = new ArrayList<>();
        String sql = "SELECT * FROM orders ORDER BY orderDate DESC";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Order o = new Order();
                int id = rs.getInt("orderID");
                o.setOrderID(id);
                o.setTableID(rs.getInt("tableID"));
                o.setTotal(rs.getDouble("total"));
                o.setOrderDate(rs.getTimestamp("orderDate"));
                o.setItems(getItemsByOrderId(con, id));
                list.addAll((Collection<? extends RestaurantOrder>) o);
            }
        }
        return list;
    }

    public List<OrderItem> getItemsByOrderId(Connection con, int orderId) throws SQLException {
        List<OrderItem> list = new ArrayList<>();
        String sql = "SELECT oi.*, d.name FROM OrderItems oi LEFT JOIN Dish d ON oi.dishId = d.id WHERE oi.orderId = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    OrderItem it = new OrderItem();
                    it.setId(rs.getInt("id"));
                    it.setOrderId(rs.getInt("orderId"));
                    it.setDishId(rs.getInt("dishId"));
                    it.setQuantity(rs.getInt("quantity"));
                    it.setUnitPrice(rs.getDouble("unitPrice"));
                    list.add(it);
                }
            }
        }
        return list;
    }
}
