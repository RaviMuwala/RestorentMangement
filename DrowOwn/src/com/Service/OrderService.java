package com.Service;

import java.sql.Connection;

import com.dao.ConnectionUtil;
import com.dao.OrderDao;
import com.model.RestaurantOrder;


public class OrderService {
    private OrderDao orderDAO;

    public OrderService(OrderDao orderDAO) {
        this.orderDAO = orderDAO;
    }

    public void placeOrder(RestaurantOrder order) throws Exception {
        if (order.getAmount() <= 0) {
            throw new Exception("Amount must be greater than 0");
        }

        // Use try-with-resources to manage connection
        try (Connection con = ConnectionUtil.getConnection()) {
            // You can add transaction management here if needed
            orderDAO.insertOrder(con, order);
        } catch (Exception e) {
            throw new Exception("Failed to place order: " + e.getMessage());
        }
    }

    public RestaurantOrder getOrderById(int orderId) throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            return orderDAO.getOrderById(con, orderId);
        } catch (Exception e) {
            throw new Exception("Error fetching order: " + e.getMessage());
        }
    }
}