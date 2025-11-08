package com.service;

import java.sql.Connection;
import java.util.List;

import com.dao.ConnectionUtil;
import com.dao.OrderDao;
import com.model.RestaurantOrder;

public class OrderService {
    private OrderDao orderDAO;

    public OrderService(OrderDao orderDAO) { this.orderDAO = orderDAO; }

    public void placeOrder(RestaurantOrder order) throws Exception {
        if (order.getAmount() <= 0) throw new Exception("Amount must be greater than 0");
        try (Connection con = ConnectionUtil.getConnection()) {
            orderDAO.insertOrder(con, order);
        } catch (Exception e) {
            throw new Exception("Failed to place order: " + e.getMessage(), e);
        }
    }

    public RestaurantOrder getOrderById(int orderId) throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            return orderDAO.getOrderById(con, orderId);
        } catch (Exception e) {
            throw new Exception("Error fetching order: " + e.getMessage(), e);
        }
    }

    public List<RestaurantOrder> getAllOrders() throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            return orderDAO.getAllOrders(con);
        } catch (Exception e) {
            throw new Exception("Error fetching orders: " + e.getMessage(), e);
        }
    }
}
