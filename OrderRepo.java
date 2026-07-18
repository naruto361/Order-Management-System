package org.example.repository;

import org.example.entity.Order;

public interface OrderRepo {
    Order findById(String orderId);
    void save(Order order);
}
