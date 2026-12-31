package com.icodeap.ecommerce.application.service;

import com.icodeap.ecommerce.application.repository.OrderProductRepository;
import com.icodeap.ecommerce.domain.Order;
import com.icodeap.ecommerce.domain.OrderProduct;

public class OrderProductService {
    private final OrderProductRepository orderProductRepository;

    public OrderProductService(OrderProductRepository orderProductRepository) {
        this.orderProductRepository = orderProductRepository;
    }

    public Iterable<OrderProduct> getOrderProducts() {
        return orderProductRepository.getOrderProducts();
    }

    public Iterable<OrderProduct> getOrderProductsByOrder(Order order) {
        return orderProductRepository.getOrderProductsByOrder(order);
    }

    public OrderProduct saveOrderProduct(OrderProduct orderProduct) {
        return orderProductRepository.saveOrderProduct(orderProduct);
    }

    public void deleteOrderProduct(OrderProduct orderProduct) {
        orderProductRepository.deleteOrderProduct(orderProduct);
    }
}
