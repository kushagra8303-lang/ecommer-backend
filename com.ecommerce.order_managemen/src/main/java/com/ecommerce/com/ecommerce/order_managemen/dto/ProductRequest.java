package com.ecommerce.com.ecommerce.order_managemen.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public record ProductRequest(
        @NotBlank String name,
        @DecimalMin("0.0") double price,
        @PositiveOrZero int stock
) {
}
