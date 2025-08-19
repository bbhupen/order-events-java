package com.example.orders.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventProcessor {

    private Map<String, Order> orders = new HashMap<>();
    private List<OrderObserver> observers = new ArrayList<>();

    public void processEvents(List<Event> events) {
        for (Event event : events) {
            processEvent(event);
        }
    }

    private void processEvent(Event event) {
    if (event instanceof OrderCreatedEvent) {
        OrderCreatedEvent e = (OrderCreatedEvent) event;
        if (!orders.containsKey(e.getOrderId())) {
            Order order = new Order(
                e.getOrderId(),
                e.getCustomerId(),
                e.getItems(),
                e.getTotalAmount()
            );
            orders.put(e.getOrderId(), order);
            order.addEvent(e);
            notifyEventProcessed(e);
            System.out.println("Order Created: " + e.getOrderId());
        } else {
            System.out.println("Warning: Order already exists: " + e.getOrderId());
        }

    } else if (event instanceof PaymentReceivedEvent) {
        PaymentReceivedEvent e = (PaymentReceivedEvent) event;
        Order order = orders.get(e.getOrderId());
        if (order != null) {
            OrderStatus oldStatus = order.getStatus();
            
            order.addEvent(e);
            double newTotalPaid = order.getAmountSoFar() + e.getAmountPaid();
            order.setAmountSoFar(newTotalPaid);

            // handle full payment or partial payment
            // can also implement logic to handle over payment
            if (newTotalPaid >= order.getTotalAmount()) {
                order.setStatus(OrderStatus.PAID);
                notifyStatusChange(order, oldStatus, order.getStatus());
            } else {
                order.setStatus(OrderStatus.PARTIALLY_PAID);
                notifyStatusChange(order, oldStatus, order.getStatus());
                System.out.println("Partial payment received, current total paid: " + newTotalPaid);
            }
            notifyEventProcessed(e);
            System.out.println("Payment received for order: " + e.getOrderId() + ", amount: " + e.getAmountPaid());
        } else {
            System.out.println("Warning: Payment event for unknown order " + e.getOrderId());
        }
    } else if (event instanceof ShippingScheduledEvent) {
        ShippingScheduledEvent e = (ShippingScheduledEvent) event;
        Order order = orders.get(e.getOrderId());
        if (order != null) {
            OrderStatus oldStatus = order.getStatus();

            // only allow shipping if order is fully paid
            if (order.getStatus() == OrderStatus.PAID) {
                order.setStatus(OrderStatus.SHIPPED);
                order.addEvent(e);
                notifyStatusChange(order, oldStatus, order.getStatus());
                notifyEventProcessed(e);
                System.out.println("Shipping scheduled for order: " + e.getOrderId());
            } else {
                System.out.println("Cannot schedule shipping for order " + e.getOrderId() + " as payment is incomplete. Current status: " + order.getStatus());
            }
        } else {
            System.out.println("Warning: Shipping event for unknown order " + e.getOrderId());
        }

    } else if (event instanceof OrderCancelledEvent) {
        OrderCancelledEvent e = (OrderCancelledEvent) event;
        Order order = orders.get(e.getOrderId());
        if (order != null) {
            OrderStatus oldStatus = order.getStatus();
            order.setStatus(OrderStatus.CANCELLED);
            order.addEvent(e);
            notifyStatusChange(order, oldStatus, order.getStatus());
            notifyEventProcessed(e);
            System.out.println("Order cancelled: " + e.getOrderId() + ", reason: " + e.getReason());
        } else {
            System.out.println("Warning: Cancellation event for unknown order " + e.getOrderId());
        }

    } else {
        System.out.println("Warning: Unknown event type received: " + event.getEventType());
    }
}


    public Map<String, Order> getOrders() {
        return orders;
    }
    
    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    private void notifyStatusChange(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        for (OrderObserver observer : observers) {
            observer.onOrderStatusChanged(order, oldStatus, newStatus);
        }
    }

    private void notifyEventProcessed(Event event) {
        for (OrderObserver observer : observers) {
            observer.onEventProcessed(event);
        }
    }

    
}
