package com.icodeap.ecommerce.infrastructure.adapter;

import com.icodeap.ecommerce.infrastructure.entity.OrderProductEntity;
import com.icodeap.ecommerce.infrastructure.entity.OrderProductPK;
import org.springframework.data.repository.CrudRepository;

public interface OrderProductCrudRepository extends CrudRepository<OrderProductEntity, OrderProductPK> {

    Iterable<OrderProductEntity> findByOrderEntity_Id(Integer orderId);
}
