package com.inventory.model;

import java.util.Objects;

/**
 * Product class represents a product in the inventory system.
 * 
 * This class encapsulates all product-related information including
 * identification, pricing, categorization, and inventory tracking details.
 */
public class Product {
    private static final double MIN_PRICE = 0.0;
    
    private int productId;
    private String productName;
    private String description;
    private double price;
    private String category;
    private String sku;

    public Product() {
    }

    /**
     * Creates a Product with specified details.
     * 
     * @param productId unique identifier for the product
     * @param productName name of the product (required, non-empty)
     * @param description product description
     * @param price product price (must be non-negative)
     * @param category product category for classification
     * @param sku stock keeping unit (required, must be unique)
     * @throws IllegalArgumentException if productName or sku is null/empty or price is negative
     */
    public Product(int productId, String productName, String description, double price, String category, String sku) {
        validateInputs(productName, price, sku);
        this.productId = productId;
        this.productName = productName;
        this.description = description;
        this.price = price;
        this.category = category;
        this.sku = sku;
    }

    /**
     * Validates product input parameters.
     * 
     * @param productName the product name to validate
     * @param price the product price to validate
     * @param sku the SKU to validate
     * @throws IllegalArgumentException if any validation fails
     */
    private static void validateInputs(String productName, double price, String sku) {
        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or empty");
        }
        if (price < MIN_PRICE) {
            throw new IllegalArgumentException("Product price cannot be negative");
        }
        if (sku == null || sku.trim().isEmpty()) {
            throw new IllegalArgumentException("SKU cannot be null or empty");
        }
    }

    // Getters and Setters
    /**
     * Gets the product ID.
     * @return the product ID
     */
    public int getProductId() {
        return productId;
    }

    /**
     * Sets the product ID.
     * @param productId the product ID to set
     */
    public void setProductId(int productId) {
        this.productId = productId;
    }

    /**
     * Gets the product name.
     * @return the product name
     */
    public String getProductName() {
        return productName;
    }

    /**
     * Sets the product name.
     * @param productName the product name to set (cannot be null or empty)
     * @throws IllegalArgumentException if productName is null or empty
     */
    public void setProductName(String productName) {
        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or empty");
        }
        this.productName = productName;
    }

    /**
     * Gets the product description.
     * @return the product description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the product description.
     * @param description the product description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the product price.
     * @return the product price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the product price.
     * @param price the product price to set (cannot be negative)
     * @throws IllegalArgumentException if price is negative
     */
    public void setPrice(double price) {
        if (price < MIN_PRICE) {
            throw new IllegalArgumentException("Product price cannot be negative");
        }
        this.price = price;
    }

    /**
     * Gets the product category.
     * @return the product category
     */
    public String getCategory() {
        return category;
    }

    /**
     * Sets the product category.
     * @param category the product category to set
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Gets the product SKU.
     * @return the product SKU
     */
    public String getSku() {
        return sku;
    }

    /**
     * Sets the product SKU.
     * @param sku the product SKU to set (cannot be null or empty)
     * @throws IllegalArgumentException if sku is null or empty
     */
    public void setSku(String sku) {
        if (sku == null || sku.trim().isEmpty()) {
            throw new IllegalArgumentException("SKU cannot be null or empty");
        }
        this.sku = sku;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", category='" + category + '\'' +
                ", sku='" + sku + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return productId == product.productId &&
                Double.compare(product.price, price) == 0 &&
                Objects.equals(productName, product.productName) &&
                Objects.equals(description, product.description) &&
                Objects.equals(category, product.category) &&
                Objects.equals(sku, product.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, productName, description, price, category, sku);
    }
}
