package com.example.orders.core;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderId;
    private String customerId;
    private List<Item> items;
    private double totalAmount;
    private double amountSoFar;
    private OrderStatus status;
    private List<Event> eventHistory;


    public Order(String orderId, String customerId, List<Item> items, double totalAmount) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = items;
        this.totalAmount = totalAmount;
        this.status = OrderStatus.PENDING;
        this.eventHistory = new ArrayList<>();
    }

    // Getters and setters

    public String getOrderId() {
        return orderId;
    }

    public OrderStatus getStatus() {
        return status;
    }
    public double getTotalAmount() {
        return totalAmount;
    }

    public double getAmountSoFar() {
        return amountSoFar;
    }

    public void setAmountSoFar(double amountSoFar){
        this.amountSoFar = amountSoFar;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public List<Event> getEventHistory() {
        return eventHistory;
    }

    public void addEvent(Event event) {
        this.eventHistory.add(event);
    }

    public static class Item {
        private String itemId;
        private int quantity;

        public Item(String itemId, int quantity) {
            this.itemId = itemId;
            this.quantity = quantity;
        }

        public String getItemId() {
            return itemId;
        }

        public int getQuantity() {
            return quantity;
        }
    }
}
