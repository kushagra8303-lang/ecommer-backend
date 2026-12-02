package com.ecommerce.com.ecommerce.order_managemen.model;

import java.util.Locale;

public enum OrderStatus {
    PENDING,
    SHIPPED,
    DELIVERED;

    public String toJson() {
        return name().toLowerCase(Locale.ROOT);
    }

    public static OrderStatus fromValue(String value) {
        return OrderStatus.valueOf(value.trim().toUpperCase(Locale.ROOT));
    }
}
