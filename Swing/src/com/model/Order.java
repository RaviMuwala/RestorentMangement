package com.model;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderID;
    private int tableID;
    private double total;
    private Timestamp orderDate;
    private List<OrderItem> items = new ArrayList<>();

    public Order() {}

    public Order(int orderID, int tableID, double total) {
        this.orderID = orderID;
        this.tableID = tableID;
        this.total = total;
    }

    // getters/setters
    public int getOrderID() { return orderID; }
    public void setOrderID(int orderID) { this.orderID = orderID; }

    public int getTableID() { return tableID; }
    public void setTableID(int tableID) { this.tableID = tableID; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public Timestamp getOrderDate() { return orderDate; }
    public void setOrderDate(Timestamp orderDate) { this.orderDate = orderDate; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }

    @Override
    public String toString() {
        return "Order{orderID=" + orderID + ", tableID=" + tableID + ", total=" + total + ", items=" + items + "}";
    }

	public String getAmount1() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getAmount() {
		// TODO Auto-generated method stub
		return null;
	}
}
