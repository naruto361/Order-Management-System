package org.example.repository;

import org.example.entity.Product;

public interface ProductRepo {
    Product findById(String productId);
    void save(Product product);
}
