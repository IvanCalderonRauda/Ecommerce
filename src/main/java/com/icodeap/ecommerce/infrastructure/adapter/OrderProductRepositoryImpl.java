package com.icodeap.ecommerce.infrastructure.adapter;

import com.icodeap.ecommerce.application.repository.OrderProductRepository;
import com.icodeap.ecommerce.domain.Order;
import com.icodeap.ecommerce.domain.OrderProduct;
import com.icodeap.ecommerce.infrastructure.entity.OrderProductEntity;
import com.icodeap.ecommerce.infrastructure.entity.OrderProductPK;
import com.icodeap.ecommerce.infrastructure.mapper.OrderProductMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class OrderProductRepositoryImpl implements OrderProductRepository {
    private final OrderProductCrudRepository orderProductCrudRepository;
    private final OrderProductMapper orderProductMapper;

    public OrderProductRepositoryImpl(OrderProductCrudRepository orderProductCrudRepository, OrderProductMapper orderProductMapper) {
        this.orderProductCrudRepository = orderProductCrudRepository;
        this.orderProductMapper = orderProductMapper;
    }

    @Override
    public Iterable<OrderProduct> getOrderProducts() {
        List<OrderProductEntity> orderProductEntities = new ArrayList<>();
        orderProductCrudRepository.findAll().forEach(orderProductEntities::add);
        return orderProductMapper.toOrderProducts(orderProductEntities);
    }

    @Override
    public Iterable<OrderProduct> getOrderProductsByOrder(Order order) {
        List<OrderProductEntity> orderProductEntities = new ArrayList<>();
        orderProductCrudRepository.findByOrderEntity_Id(order.getId()).forEach(orderProductEntities::add);
        return orderProductMapper.toOrderProducts(orderProductEntities);
    }

    @Override
    public OrderProduct saveOrderProduct(OrderProduct orderProduct) {
        OrderProductEntity orderProductEntity = orderProductMapper.toOrderProductEntity(orderProduct);
        return orderProductMapper.toOrderProduct(orderProductCrudRepository.save(orderProductEntity));
    }

    @Override
    public void deleteOrderProduct(OrderProduct orderProduct) {
        OrderProductPK orderProductPK = new OrderProductPK(
                orderProduct.getOrder().getId(),
                orderProduct.getProduct().getId());
        orderProductCrudRepository.deleteById(orderProductPK);
    }
}
