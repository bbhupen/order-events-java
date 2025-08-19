package com.example.orders.core;

public class LoggerObserver implements OrderObserver {

    @Override
    public void onOrderStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        System.out.println("[Logger] Order " + order.getOrderId() + " status changed from " + oldStatus + " to " + newStatus);
    }

    @Override
    public void onEventProcessed(Event event) {
        System.out.println("[Logger] Processed event: " + event.getEventType() + " (ID: " + event.getEventId() + ")");
    }
}
