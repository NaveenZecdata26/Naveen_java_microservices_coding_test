package com.example.orderservice.service;

import com.example.orderservice.dto.CreateOrderRequest;
import com.example.orderservice.exception.InvalidOrderStatusTransitionException;
import com.example.orderservice.exception.OrderNotFoundException;
import com.example.orderservice.model.Order;
import com.example.orderservice.model.OrderStatus;
import com.example.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository orderRepository;

    public Order createOrder(CreateOrderRequest request) {
        String orderId = UUID.randomUUID().toString();
        Order order = new Order(orderId, request.getCustomerName(), request.getAmount(), OrderStatus.NEW);
        orderRepository.save(order);
        LOGGER.info("Created orderId={} for customer={} with amount={}", orderId, request.getCustomerName(), request.getAmount());
        return order;
    }

    public Order getOrderById(String orderId) {
        return orderRepository.findById(orderId).orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    public Order updateOrderStatus(String orderId, OrderStatus newStatus) {
        Order order = getOrderById(orderId);
        OrderStatus currentStatus = order.getStatus();

        if (!isValidTransition(currentStatus, newStatus)) {
            LOGGER.warn("Invalid transition for orderId={} from {} to {}", orderId, currentStatus, newStatus);
            throw new InvalidOrderStatusTransitionException(currentStatus, newStatus);
        }

        order.setStatus(newStatus);
        orderRepository.save(order);
        LOGGER.info("Updated orderId={} status {} -> {}", orderId, currentStatus, newStatus);
        return order;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    private boolean isValidTransition(OrderStatus current, OrderStatus next) {
        if (current == OrderStatus.NEW && next == OrderStatus.PROCESSING) {
            return true;
        }
        return current == OrderStatus.PROCESSING && next == OrderStatus.COMPLETED;
    }
}
