package com.ecommerce.com.ecommerce.order_managemen.repository;

import com.ecommerce.com.ecommerce.order_managemen.model.Order;
import com.ecommerce.com.ecommerce.order_managemen.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
    Page<Order> findByStatus(OrderStatus status, Pageable pageable);

    Page<Order> findByCustomerNameContainingIgnoreCase(String search, Pageable pageable);

    Page<Order> findByCustomerNameContainingIgnoreCaseAndStatus(
            String search, OrderStatus status, Pageable pageable);
}
