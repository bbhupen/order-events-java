# Event-Driven Order Processing System

## Overview

This project is a simple event-driven order processing backend implemented in Java. It simulates processing e-commerce orders through events such as order creation, payments, shipping scheduling, and cancellations.

---

## Requirements

- **Java 17 or higher**  
- **Apache Maven** (for build and dependency management)  
- Command-line terminal for running Maven and Java commands

---

## Getting Started

1. **Clone the repository**: `git clone https://github.com/bbhupen/order-events-java.git`


2. **Navigate into the project directory**: `cd order-events-java`

3. **Build the project:** Run the following Maven command to clean and build the project, including downloading dependencies: `mvn clean package`

4. This will produce a runnable JAR in the `target/` directory, e.g., `order-events-java-1.0-SNAPSHOT-shaded.jar`.

---

## How to Run

To run the application, provide a path to your input JSON events file (e.g., `test.json`). Each line in the file should contain a JSON object representing a single event.

Example command:
`java -jar target/order-events-java-1.0-SNAPSHOT.jar test.json`



Where:
- `/path/to/test.json` is the path to your events input file.

---

## Input File Format (`test.json`)

The input file should contain one event JSON object per line, for example:

```{"eventId": "e1", "timestamp": "2025-07-29T10:00:00Z", "eventType": "OrderCreated", "orderId": "ORD001", "customerId": "CUST001", "items": [{"itemId": "P001", "qty": 2}], "totalAmount": 100.00}
{"eventId": "e2", "timestamp": "2025-07-29T10:05:00Z", "eventType": "PaymentReceived", "orderId": "ORD001", "amountPaid": 90.00}
{"eventId": "e3", "timestamp": "2025-07-29T10:10:00Z", "eventType": "PaymentReceived", "orderId": "ORD001", "amountPaid": 10.00}
{"eventId": "e4", "timestamp": "2025-07-30T09:00:00Z", "eventType": "ShippingScheduled", "orderId": "ORD001", "shippingDate": "2025-07-31T12:00:00Z"}
{"eventId": "e5", "timestamp": "2025-07-29T10:00:00Z", "eventType": "OrderCreated", "orderId": "ORD002", "customerId": "CUST001", "items": [{"itemId": "P001", "qty": 2}], "totalAmount": 100.00}
{"eventId": "e6", "timestamp": "2025-07-30T15:00:00Z", "eventType": "OrderCancelled", "orderId": "ORD002", "reason": "Customer request"}
```

---

## Features

- Reads events from a JSON file line-by-line.
- Processes events chronologically to update order lifecycle states (`PENDING`, `PARTIALLY_PAID`, `PAID`, `SHIPPED`, `CANCELLED`).
- Supports partial and full payments.
- Prevents shipping until full payment is received.
- Notifies observers on important events and status changes.
- Uses Observer pattern for flexible logging and alerting.

---

## Notes

- Ensure Java 17+ is installed and available in your system’s PATH.
- Ensure Maven is installed to build the project.
- You can customize or extend observers for additional functionalities as needed.

---

Feel free to raise any issues or contribute improvements!

---

*This project was developed as an example of event-driven architecture and domain-driven design with Java.*



