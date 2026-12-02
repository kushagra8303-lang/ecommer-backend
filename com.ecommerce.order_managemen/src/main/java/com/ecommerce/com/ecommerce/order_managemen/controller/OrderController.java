package com.ecommerce.com.ecommerce.order_managemen.controller;

import com.ecommerce.com.ecommerce.order_managemen.dto.OrderResponse;
import com.ecommerce.com.ecommerce.order_managemen.dto.PageResponse;
import com.ecommerce.com.ecommerce.order_managemen.model.OrderStatus;
import com.ecommerce.com.ecommerce.order_managemen.service.OrderService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public PageResponse<OrderResponse> find(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page) {
        if (page < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Page index must not be negative");
        }
        OrderStatus parsedStatus = null;
        if (status != null && !status.isBlank()) {
            try {
                parsedStatus = OrderStatus.fromValue(status);
            } catch (IllegalArgumentException exception) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid order status", exception);
            }
        }
        var pageable = PageRequest.of(page, 10, Sort.by(Sort.Direction.ASC, "customerName"));
        return PageResponse.from(orderService.find(search, parsedStatus, pageable).map(OrderResponse::from));
    }
}
