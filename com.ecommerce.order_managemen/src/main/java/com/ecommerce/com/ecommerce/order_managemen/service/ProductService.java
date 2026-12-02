package com.ecommerce.com.ecommerce.order_managemen.service;

import com.ecommerce.com.ecommerce.order_managemen.dto.ProductRequest;
import com.ecommerce.com.ecommerce.order_managemen.model.Product;
import com.ecommerce.com.ecommerce.order_managemen.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Page<Product> findAll(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    public Product findById(UUID id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }

    public Product create(ProductRequest request) {
        return productRepository.save(new Product(request.name().trim(), request.price(), request.stock()));
    }

    public Product update(UUID id, ProductRequest request) {
        Product product = findById(id);
        product.setName(request.name().trim());
        product.setPrice(request.price());
        product.setStock(request.stock());
        return productRepository.save(product);
    }

    public void delete(UUID id) {
        Product product = findById(id);
        productRepository.delete(product);
    }
}
