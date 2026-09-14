package com.inventory.repository;

import com.inventory.model.Product;
import java.util.List;

public interface ProductRepository {
    Product findById(int id);
    List<Product> findAll();
    void save(Product product);
    void delete(int id);
}
