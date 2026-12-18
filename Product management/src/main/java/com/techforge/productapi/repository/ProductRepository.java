
package com.techforge.productapi.repository;

import java.util.List;

import com.techforge.productapi.model.Product;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Long> {

    // SEARCH PRODUCTS BY NAME
    List<Product> findByNameContainingIgnoreCase(String name);

    // FIND PRODUCTS BY CATEGORY
    List<Product> findByCategoryIgnoreCase(String category);

    // CHECK WHETHER PRODUCT EXISTS BY NAME
    boolean existsByNameIgnoreCase(String name);
}
