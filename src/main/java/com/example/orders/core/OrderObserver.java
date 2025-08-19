package com.example.orders.core;

/**
 * Observer interface to listen for order status changes or new events processed.
 */
public interface OrderObserver {
    void onOrderStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus);
    void onEventProcessed(Event event);
}
