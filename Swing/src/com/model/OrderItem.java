package com.model;

public class OrderItem {
    private int id;
    private int orderId;
    private int dishId;
    private int quantity;
    private double unitPrice;

    public OrderItem() {}

    public OrderItem(int id, int orderId, int dishId, int quantity, double unitPrice) {
        this.id = id;
        this.orderId = orderId;
        this.dishId = dishId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    // getters/setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public int getDishId() { return dishId; }
    public void setDishId(int dishId) { this.dishId = dishId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public double getLineTotal() { return unitPrice * quantity; }

    @Override
    public String toString() {
        return "OrderItem{id=" + id + ", dishId=" + dishId + ", qty=" + quantity + ", unitPrice=" + unitPrice + "}";
    }
}
