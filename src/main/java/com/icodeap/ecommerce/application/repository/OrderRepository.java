package com.icodeap.ecommerce.application.repository;

import com.icodeap.ecommerce.domain.Order;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository {
    Iterable<Order> getOrders();
    Order getOrderById(Integer id);
    Order saveOrder(Order order);
    void deleteOrderById(Integer id);
}
