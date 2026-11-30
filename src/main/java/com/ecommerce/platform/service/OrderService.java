
package com.ecommerce.platform.service;

import com.ecommerce.platform.model.Order;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final List<Order> orders = new ArrayList<>();

    private final AtomicLong idGenerator = new AtomicLong(1);

    public Order createOrder(Order order) {

        order.setId(idGenerator.getAndIncrement());

        order.setStatus("PENDING");

        order.setCreatedAt(LocalDateTime.now());

        orders.add(order);

        return order;
    }

    public List<Order> getAllOrders() {
        return orders;
    }
}
