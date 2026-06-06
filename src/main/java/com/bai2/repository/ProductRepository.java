package com.bai2.repository;

import com.bai2.entity.Product;

import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findById(String id);

    Product save(Product product);
}