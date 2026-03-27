# Order Management Microservice

Spring Boot microservice that manages orders in memory and exposes REST APIs for create, read, update status, and list operations.

## Tech Stack
- Java 8+
- Spring Boot 2.7
- Spring Web
- Spring Boot Actuator
- Bean Validation
- JUnit 5

## Features Implemented
- `POST /api/v1/orders` to create an order
- `GET /api/v1/orders/{orderId}` to fetch order by id
- `PUT /api/v1/orders/{orderId}/status` to update status
- `GET /api/v1/orders` to list all orders
- `POST /api/v1/orders` returns `Location` header to the created resource
- In-memory thread-safe storage
- Validation for mandatory fields and positive amount
- Global exception handling with proper HTTP status codes
- Basic operational endpoints via Actuator (`/actuator/health`, `/actuator/metrics`)
- Separate API response DTO (`OrderResponse`) to avoid leaking internal domain model

## Status Transition Rules
- `NEW -> PROCESSING`
- `PROCESSING -> COMPLETED`

Any other transition returns `400 Bad Request`.

## Error Handling
- Order not found -> `404 Not Found`
- Validation failures (missing required fields, invalid amount) -> `400 Bad Request`
- Invalid status transition -> `400 Bad Request`

## Run Locally
```bash
mvn spring-boot:run
```

## Run Tests
```bash
mvn test
```

## Sample Requests

### Create Order
```bash
curl -X POST http://localhost:8080/api/v1/orders \
  -H "Content-Type: application/json" \
  -d '{"customerName":"John","amount":250.5}'
```

### Get Order
```bash
curl http://localhost:8080/api/v1/orders/{orderId}
```

### Update Status
```bash
curl -X PUT http://localhost:8080/api/v1/orders/{orderId}/status \
  -H "Content-Type: application/json" \
  -d '{"status":"PROCESSING"}'
```

### List All Orders
```bash
curl http://localhost:8080/api/v1/orders
```
