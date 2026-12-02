package com.ecommerce.com.ecommerce.order_managemen.service;

import com.ecommerce.com.ecommerce.order_managemen.model.Order;
import com.ecommerce.com.ecommerce.order_managemen.model.OrderStatus;
import com.ecommerce.com.ecommerce.order_managemen.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> find(String search, OrderStatus status) {
        boolean hasSearch = search != null && !search.isBlank();
        if (hasSearch && status != null) {
            return orderRepository.findByCustomerNameContainingIgnoreCaseAndStatusOrderByCustomerNameAsc(
                    search.trim(), status);
        }
        if (hasSearch) {
            return orderRepository.findByCustomerNameContainingIgnoreCaseOrderByCustomerNameAsc(search.trim());
        }
        if (status != null) {
            return orderRepository.findByStatusOrderByCustomerNameAsc(status);
        }
        return orderRepository.findAllByOrderByCustomerNameAsc();
    }
}
