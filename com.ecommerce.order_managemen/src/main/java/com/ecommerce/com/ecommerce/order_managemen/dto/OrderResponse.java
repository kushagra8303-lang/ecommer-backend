package com.ecommerce.com.ecommerce.order_managemen.dto;

import com.ecommerce.com.ecommerce.order_managemen.model.Order;

import java.util.List;
import java.util.UUID;

public record OrderResponse(
        UUID id,
        String customerName,
        List<UUID> productIds,
        double totalAmount,
        String status
) {
    public static OrderResponse from(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getCustomerName(),
                order.getProductIds(),
                order.getTotalAmount(),
                order.getStatus().toJson()
        );
    }
}
