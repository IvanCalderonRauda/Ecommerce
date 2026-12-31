package com.icodeap.ecommerce.infrastructure.mapper;

import com.icodeap.ecommerce.domain.Order;
import com.icodeap.ecommerce.domain.OrderProduct;
import com.icodeap.ecommerce.infrastructure.entity.OrderEntity;
import com.icodeap.ecommerce.infrastructure.entity.OrderProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ProductMapper.class})
public interface OrderProductMapper {
    @Mappings({
            @Mapping(source = "productEntity", target = "product"),
            @Mapping(source = "orderEntity", target = "order", qualifiedByName = "orderBasic"),
            @Mapping(source = "quantity", target = "quantity"),
            @Mapping(source = "price", target = "price")
    })
    OrderProduct toOrderProduct(OrderProductEntity orderProductEntity);

    List<OrderProduct> toOrderProducts(List<OrderProductEntity> orderProductEntities);

    @Mappings({
            @Mapping(source = "product", target = "productEntity"),
            @Mapping(source = "order", target = "orderEntity", qualifiedByName = "orderEntityBasic"),
            @Mapping(source = "product.id", target = "orderProductPK.productId"),
            @Mapping(source = "order.id", target = "orderProductPK.orderId"),
            @Mapping(source = "quantity", target = "quantity"),
            @Mapping(source = "price", target = "price")
    })
    OrderProductEntity toOrderProductEntity(OrderProduct orderProduct);

    @Named("orderBasic")
    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "userId", target = "userId"),
            @Mapping(source = "status", target = "status"),
            @Mapping(source = "dateCreated", target = "dateCreated"),
            @Mapping(target = "orderProducts", ignore = true)
    })
    Order toOrderBasic(OrderEntity orderEntity);

    @Named("orderEntityBasic")
    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "userId", target = "userId"),
            @Mapping(source = "status", target = "status"),
            @Mapping(source = "dateCreated", target = "dateCreated"),
            @Mapping(target = "orderProducts", ignore = true)
    })
    OrderEntity toOrderEntityBasic(Order order);
}
