package com.service;

import com.dao.ConnectionUtil;
import com.dao.OrderDao;
import com.model.Order;
import com.model.OrderItem;
import com.model.RestaurantOrder;

import java.sql.Connection;
import java.util.List;

public class OrderService {
    private OrderDao orderDao;
    public OrderService(OrderDao orderDao) { this.orderDao = orderDao; }

    // place new order with items; returns generated order id
    public int placeOrder(int tableId, List<OrderItem> items) throws Exception {
        if (items == null || items.isEmpty()) throw new Exception("Cart empty");
        double total = 0;
        for (OrderItem it : items) {
            if (it.getQuantity() <= 0) throw new Exception("Invalid quantity for dish " + it.getDishId());
            total += it.getUnitPrice() * it.getQuantity();
        }

        try (Connection con = ConnectionUtil.getConnection()) {
            Order order = new Order();
            order.setTableID(tableId);
            order.setTotal(total);
            order.setItems(items);
            int orderId = orderDao.createOrder(con, order);
            return orderId;
        } catch (Exception e) {
            throw new Exception("Failed to place order: " + e.getMessage(), e);
        }
    }

    public Order getOrderById(int orderId) throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            return orderDao.getOrderById(con, orderId);
        }
    }

    public List<RestaurantOrder> getAllOrders() throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            return orderDao.getAllOrders(con);
        }
    }

	public void placeOrder(RestaurantOrder order) {
		// TODO Auto-generated method stub
		
	}

	public void placeOrder1(RestaurantOrder order) {
		// TODO Auto-generated method stub
		
	}
}
