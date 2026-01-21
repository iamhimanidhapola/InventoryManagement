package com.inventory.service;

import com.inventory.model.Product;
import com.inventory.repository.ProductRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * ProductService handles business logic for Product operations.
 * 
 * Provides validation, error handling, and orchestrates product-related
 * database operations through the ProductRepository.
 */
public class ProductService {
    private final ProductRepository productRepository;

    /**
     * Creates a ProductService instance.
     */
    public ProductService() {
        this.productRepository = new ProductRepository();
    }

    /**
     * Adds a new product to the system.
     * 
     * @param product the product to add (cannot be null)
     * @throws SQLException if database operation fails
     * @throws IllegalArgumentException if product data is invalid
     */
    public void addProduct(Product product) throws SQLException {
        Objects.requireNonNull(product, "Product cannot be null");
        productRepository.save(product);
    }

    /**
     * Retrieves a product by ID.
     * 
     * @param productId the product ID to search for
     * @return an Optional containing the product if found
     * @throws SQLException if database operation fails
     */
    public Optional<Product> getProductById(int productId) throws SQLException {
        if (productId <= 0) {
            throw new IllegalArgumentException("Product ID must be positive");
        }
        return productRepository.findById(productId);
    }

    /**
     * Retrieves all products in the system.
     * 
     * @return a list of all products
     * @throws SQLException if database operation fails
     */
    public List<Product> getAllProducts() throws SQLException {
        return productRepository.findAll();
    }

    /**
     * Retrieves products filtered by category.
     * 
     * @param category the category to filter by
     * @return a list of products in the specified category
     * @throws SQLException if database operation fails
     * @throws IllegalArgumentException if category is invalid
     */
    public List<Product> getProductsByCategory(String category) throws SQLException {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty");
        }
        return productRepository.findByCategory(category);
    }

    /**
     * Updates an existing product.
     * 
     * @param product the product with updated data
     * @throws SQLException if database operation fails
     * @throws IllegalArgumentException if product data is invalid
     */
    public void updateProduct(Product product) throws SQLException {
        Objects.requireNonNull(product, "Product cannot be null");
        if (product.getProductId() <= 0) {
            throw new IllegalArgumentException("Invalid product ID");
        }
        productRepository.update(product);
    }

    /**
     * Deletes a product by ID.
     * 
     * @param productId the product ID to delete
     * @throws SQLException if database operation fails
     * @throws IllegalArgumentException if product ID is invalid
     */
    public void deleteProduct(int productId) throws SQLException {
        if (productId <= 0) {
            throw new IllegalArgumentException("Invalid product ID");
        }
        productRepository.delete(productId);
    }
}
