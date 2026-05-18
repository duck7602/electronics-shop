package com.shop.electronicshop.repository;

import com.shop.electronicshop.entity.Order;
import com.shop.electronicshop.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface IOrderRepository extends JpaRepository<Order, Integer>, JpaSpecificationExecutor<Order> {

    List<Order> findByUserIdOrderByCreatedDesc(Integer userId);

    List<Order> findByUserIdAndStatusOrderByCreatedDesc(Integer userId, OrderStatus status);

}
