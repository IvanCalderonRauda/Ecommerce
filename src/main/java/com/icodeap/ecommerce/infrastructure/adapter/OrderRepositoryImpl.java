package com.icodeap.ecommerce.infrastructure.adapter;

import com.icodeap.ecommerce.application.repository.OrderRepository;
import com.icodeap.ecommerce.domain.Order;
import com.icodeap.ecommerce.infrastructure.entity.OrderEntity;
import com.icodeap.ecommerce.infrastructure.mapper.OrderMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class OrderRepositoryImpl implements OrderRepository {
    private final OrderCrudRepository orderCrudRepository;
    private final OrderMapper orderMapper;

    public OrderRepositoryImpl(OrderCrudRepository orderCrudRepository, OrderMapper orderMapper) {
        this.orderCrudRepository = orderCrudRepository;
        this.orderMapper = orderMapper;
    }

    @Override
    public Iterable<Order> getOrders() {
        List<OrderEntity> orderEntities = new ArrayList<>();
        orderCrudRepository.findAll().forEach(orderEntities::add);
        return orderMapper.toOrders(orderEntities);
    }

    @Override
    public Order getOrderById(Integer id) {
        return orderMapper.toOrder(orderCrudRepository.findById(id).orElse(null));
    }

    @Override
    public Order saveOrder(Order order) {
        return orderMapper.toOrder(orderCrudRepository.save(orderMapper.toOrderEntity(order)));
    }

    @Override
    public void deleteOrderById(Integer id) {
        orderCrudRepository.deleteById(id);
    }
}
