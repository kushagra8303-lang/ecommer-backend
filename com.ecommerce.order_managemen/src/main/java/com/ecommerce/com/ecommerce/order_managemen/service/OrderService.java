package com.ecommerce.com.ecommerce.order_managemen.service;

import com.ecommerce.com.ecommerce.order_managemen.model.Order;
import com.ecommerce.com.ecommerce.order_managemen.model.OrderStatus;
import com.ecommerce.com.ecommerce.order_managemen.repository.OrderRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Page<Order> find(String search, OrderStatus status, Pageable pageable) {
        boolean hasSearch = search != null && !search.isBlank();
        if (hasSearch && status != null) {
            return orderRepository.findByCustomerNameContainingIgnoreCaseAndStatus(
                    search.trim(), status, pageable);
        }
        if (hasSearch) {
            return orderRepository.findByCustomerNameContainingIgnoreCase(search.trim(), pageable);
        }
        if (status != null) {
            return orderRepository.findByStatus(status, pageable);
        }
        return orderRepository.findAll(pageable);
    }
}
