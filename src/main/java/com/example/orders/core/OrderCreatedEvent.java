package com.example.orders.core;

import java.time.Instant;
import java.util.List;

public class OrderCreatedEvent extends Event {
    private String orderId;
    private String customerId;
    private List<Order.Item> items;
    private double totalAmount;

    public OrderCreatedEvent(String eventId, Instant timestamp, String orderId, String customerId, List<Order.Item> items, double totalAmount) {
        super(eventId, timestamp, "OrderCreated");
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = items;
        this.totalAmount = totalAmount;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<Order.Item> getItems() {
        return items;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
