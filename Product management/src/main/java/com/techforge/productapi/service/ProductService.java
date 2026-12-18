
package com.techforge.productapi.service;

import com.techforge.productapi.dto.ProductRequest;
import com.techforge.productapi.model.Product;
import com.techforge.productapi.repository.ProductRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // GET ALL PRODUCTS
    public List<Product> getAll() {
        return repository.findAll();
    }

    // GET PRODUCT BY ID
    public Product getById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found with id: " + id));
    }

    // ADD NEW PRODUCT
    public Product create(ProductRequest request) {

        Product product = new Product(
                request.name().trim(),
                request.description() == null
                        ? null : request.description().trim(),
                request.price(),
                request.quantity(),
                request.category().trim(),
                request.active()
        );

        return repository.save(product);
    }

    // UPDATE EXISTING PRODUCT
    public Product update(Long id, ProductRequest request) {

        Product product = getById(id);

        product.setName(request.name().trim());

        product.setDescription(
                request.description() == null
                        ? null : request.description().trim());

        product.setPrice(request.price());
        product.setQuantity(request.quantity());
        product.setCategory(request.category().trim());
        product.setActive(request.active());

        return repository.save(product);
    }

    // DELETE PRODUCT
    public void delete(Long id) {

        Product product = getById(id);

        repository.delete(product);
    }

    // FILTER PRODUCTS BY CATEGORY
    public List<Product> getByCategory(String category) {

        return repository.findByCategoryIgnoreCase(category.trim());
    }
}
