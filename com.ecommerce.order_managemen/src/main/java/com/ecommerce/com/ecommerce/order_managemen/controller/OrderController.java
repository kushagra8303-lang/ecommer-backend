package com.ecommerce.com.ecommerce.order_managemen.controller;

import com.ecommerce.com.ecommerce.order_managemen.dto.OrderResponse;
import com.ecommerce.com.ecommerce.order_managemen.model.Order;
import com.ecommerce.com.ecommerce.order_managemen.model.OrderStatus;
import com.ecommerce.com.ecommerce.order_managemen.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<OrderResponse> find(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String status) {
        OrderStatus parsedStatus = null;
        if (status != null && !status.isBlank()) {
            try {
                parsedStatus = OrderStatus.fromValue(status);
            } catch (IllegalArgumentException exception) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid order status", exception);
            }
        }
        return orderService.find(search, parsedStatus).stream()
                .map(OrderResponse::from)
                .collect(Collectors.toList());
    }
}
