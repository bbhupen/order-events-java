package com.example.orders.core;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class EventLoader {

    private final ObjectMapper mapper = new ObjectMapper();
    public List<Event> loadEvents(String filePath) throws IOException {
        List<Event> events = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                JsonNode node = mapper.readTree(line);
                if (!node.has("eventType")) {
                    continue; // skip invalid event
                }
                String eventType = node.get("eventType").asText();

                // Parse common fields
                String eventId = node.get("eventId").asText();
                Instant timestamp = Instant.parse(node.get("timestamp").asText());

                switch (eventType) {
                    case "OrderCreated":
                        String orderId = node.get("orderId").asText();
                        String customerId = node.get("customerId").asText();
                        List<Order.Item> items = new ArrayList<>();
                        ArrayNode itemsNode = (ArrayNode) node.get("items");
                        for (JsonNode itemNode : itemsNode) {
                            String itemId = itemNode.get("itemId").asText();
                            int qty = itemNode.get("qty").asInt();
                            items.add(new Order.Item(itemId, qty));
                        }
                        double totalAmount = node.get("totalAmount").asDouble();

                        events.add(new OrderCreatedEvent(eventId, timestamp, orderId, customerId, items, totalAmount));
                        break;

                    case "PaymentReceived":
                        orderId = node.get("orderId").asText();
                        double amountPaid = node.get("amountPaid").asDouble();
                        events.add(new PaymentReceivedEvent(eventId, timestamp, orderId, amountPaid));
                        break;

                    case "ShippingScheduled":
                        orderId = node.get("orderId").asText();
                        Instant shippingDate = Instant.parse(node.get("shippingDate").asText());
                        events.add(new ShippingScheduledEvent(eventId, timestamp, orderId, shippingDate));
                        break;

                    case "OrderCancelled":
                        orderId = node.get("orderId").asText();
                        String reason = node.get("reason").asText();
                        events.add(new OrderCancelledEvent(eventId, timestamp, orderId, reason));
                        break;

                    default:
                        System.out.println("Warning: Unknown event type " + eventType);
                }
            }
        }

        return events;
    }
}