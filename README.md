# Lab: Microservices Notification System

## Goal
Build a Decoupled Microservices system consisting of an **Order Service** and a **Notification Service**.

## Architecture
`[Order Service]` --(OrderPlacedEvent)--> `[Kafka]` --(Consumes)--> `[Notification Service]`

## Requirements

### Service 1: Order Service (Producer)
-   **Endpoint**: `POST /orders`
-   **Body**: `{ "orderId": 123, "email": "customer@example.com", "total": 99.99 }`
-   **Logic**:
    1.  Save Order (Mock/Log this).
    2.  Publish JSON event to topic `orders`.
    3.  Return `201 CREATED`.

### Service 2: Notification Service (Consumer)
-   **Listener**: Listen to topic `orders`.
-   **Logic**:
    1.  Deserialize JSON.
    2.  Print: "SENDING EMAIL TO: [email]... Order [id] Confirmed!"

## Steps
1.  Create 2 separate folders/projects (or 2 modules).
2.  Run Kafka (Docker).
3.  Start Notification Service.
4.  Start Order Service.
5.  Use Postman to create an order.
6.  Observe Notification Service logs.

## Bonus
-   Use `Spring Cloud Stream` (or just `Spring Kafka` is fine).
