package com.example.orders.core;

import java.time.Instant;

public class ShippingScheduledEvent extends Event{
    private String orderId;
    private Instant shippingDate;

    public ShippingScheduledEvent(String eventId, Instant timestamp, String orderId, Instant shippingDate) {
        super(eventId, timestamp, "ShippingScheduled");
        this.orderId = orderId;
        this.shippingDate = shippingDate;
    }

    public String getOrderId() {
        return orderId;
    }

    public Instant getShippingDate() {
        return shippingDate;
    }

}
