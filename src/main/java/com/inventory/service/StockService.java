package com.inventory.service;

import com.inventory.repository.ProductRepository;

public class StockService {
    private final ProductRepository productRepository;

    public StockService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void addStock(int productId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        // Planned: find product, increase quantity, save product.
    }

    public void removeStock(int productId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        // Planned: check availability, decrease quantity, save product.
    }
}
