package com.ecommerce.com.ecommerce.order_managemen.config;

import com.ecommerce.com.ecommerce.order_managemen.model.Order;
import com.ecommerce.com.ecommerce.order_managemen.model.OrderStatus;
import com.ecommerce.com.ecommerce.order_managemen.model.Product;
import com.ecommerce.com.ecommerce.order_managemen.repository.OrderRepository;
import com.ecommerce.com.ecommerce.order_managemen.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SampleDataSeeder {
    @Bean
    CommandLineRunner seedSampleData(ProductRepository productRepository, OrderRepository orderRepository) {
        return args -> {
            if (productRepository.count() != 0 || orderRepository.count() != 0) {
                return;
            }

            List<Product> products = productRepository.saveAll(List.of(
                    new Product("Wireless Headphones", 79.99, 42),
                    new Product("Smart Watch", 129.50, 25),
                    new Product("Bluetooth Speaker", 49.95, 60),
                    new Product("USB-C Charger", 24.99, 100),
                    new Product("Laptop Stand", 39.00, 35)
            ));

            List<String> customers = List.of(
                    "Alex Morgan", "Jamie Lee", "Taylor Kim", "Jordan Smith", "Casey Brown",
                    "Riley Davis", "Morgan Chen", "Avery Patel", "Quinn Wilson", "Drew Garcia",
                    "Sam Taylor", "Cameron Brooks", "Robin Clark", "Skyler Reed", "Emerson Park"
            );
            OrderStatus[] statuses = OrderStatus.values();
            for (int index = 0; index < customers.size(); index++) {
                Product first = products.get(index % products.size());
                Product second = products.get((index + 1) % products.size());
                List<Product> selectedProducts = index % 2 == 0 ? List.of(first, second) : List.of(first);
                double total = selectedProducts.stream().mapToDouble(Product::getPrice).sum();
                List<java.util.UUID> productIds = selectedProducts.stream().map(Product::getId).toList();
                orderRepository.save(new Order(
                        customers.get(index), productIds, total, statuses[index % statuses.length]));
            }
        };
    }
}
