package com.example.orderservice.service;

import com.example.orderservice.dto.CreateOrderRequest;
import com.example.orderservice.exception.InvalidOrderStatusTransitionException;
import com.example.orderservice.exception.OrderNotFoundException;
import com.example.orderservice.model.Order;
import com.example.orderservice.model.OrderStatus;
import com.example.orderservice.repository.InMemoryOrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService(new InMemoryOrderRepository());
    }

    @Test
    void shouldAllowValidAndRejectInvalidStatusTransitions() {
        CreateOrderRequest request = new CreateOrderRequest();
        request.setCustomerName("Alice");
        request.setAmount(150.0);

        Order order = orderService.createOrder(request);
        assertEquals(OrderStatus.NEW, order.getStatus());

        Order processingOrder = orderService.updateOrderStatus(order.getOrderId(), OrderStatus.PROCESSING);
        assertEquals(OrderStatus.PROCESSING, processingOrder.getStatus());

        Order completedOrder = orderService.updateOrderStatus(order.getOrderId(), OrderStatus.COMPLETED);
        assertEquals(OrderStatus.COMPLETED, completedOrder.getStatus());

        assertThrows(
                InvalidOrderStatusTransitionException.class,
                () -> orderService.updateOrderStatus(order.getOrderId(), OrderStatus.PROCESSING)
        );
    }

    @Test
    void shouldThrowNotFoundForUnknownOrderId() {
        assertThrows(OrderNotFoundException.class, () -> orderService.getOrderById("missing-id"));
    }

    @Test
    void shouldReturnCreatedOrderInList() {
        CreateOrderRequest request = new CreateOrderRequest();
        request.setCustomerName("Eve");
        request.setAmount(200.0);
        Order created = orderService.createOrder(request);

        boolean found = orderService.getAllOrders()
                .stream()
                .anyMatch(order -> order.getOrderId().equals(created.getOrderId()));

        assertFalse(orderService.getAllOrders().isEmpty());
        assertTrue(found);
    }
}
