package com.ecommerce.com.ecommerce.order_managemen.repository;

import com.ecommerce.com.ecommerce.order_managemen.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
}
