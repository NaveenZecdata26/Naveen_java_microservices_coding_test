package com.example.orderservice.repository;

import com.example.orderservice.model.Order;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    void save(Order order);

    Optional<Order> findById(String orderId);

    List<Order> findAll();
}
