package com.example.orders.core;

public class AlertObserver implements OrderObserver {

    @Override
    public void onOrderStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        if (newStatus == OrderStatus.CANCELLED || newStatus == OrderStatus.SHIPPED) {
            System.out.println("[Alert] Alert for Order " + order.getOrderId() + ": Status changed to " + newStatus);
        }
    }

    @Override
    public void onEventProcessed(Event event) {
        // we can put here any logic that needs to be executed when an event is processed
    }
}
