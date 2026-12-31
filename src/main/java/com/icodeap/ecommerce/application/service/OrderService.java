package com.icodeap.ecommerce.application.service;

import com.icodeap.ecommerce.application.repository.OrderRepository;
import com.icodeap.ecommerce.domain.Order;

public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Iterable<Order> getOrders() {
        return orderRepository.getOrders();
    }

    public Order getOrderById(Integer id) {
        return orderRepository.getOrderById(id);
    }

    public Order saveOrder(Order order) {
        return orderRepository.saveOrder(order);
    }

    public void deleteOrderById(Integer id) {
        orderRepository.deleteOrderById(id);
    }
}
