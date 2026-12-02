package com.ecommerce.com.ecommerce.order_managemen.repository;

import com.ecommerce.com.ecommerce.order_managemen.model.Order;
import com.ecommerce.com.ecommerce.order_managemen.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
    List<Order> findAllByOrderByCustomerNameAsc();

    List<Order> findByStatusOrderByCustomerNameAsc(OrderStatus status);

    List<Order> findByCustomerNameContainingIgnoreCaseOrderByCustomerNameAsc(String search);

    List<Order> findByCustomerNameContainingIgnoreCaseAndStatusOrderByCustomerNameAsc(
            String search, OrderStatus status);
}
