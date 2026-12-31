package com.icodeap.ecommerce.application.repository;

import com.icodeap.ecommerce.domain.Order;
import com.icodeap.ecommerce.domain.OrderProduct;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderProductRepository {
    Iterable<OrderProduct> getOrderProducts();
    Iterable<OrderProduct> getOrderProductsByOrder(Order order);
    OrderProduct saveOrderProduct(OrderProduct orderProduct);
    void deleteOrderProduct(OrderProduct orderProduct);
}
