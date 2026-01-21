package com.inventory.repository;

import com.inventory.model.Product;
import com.inventory.database.DatabaseManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * ProductRepository handles all database operations for Product entities.
 * 
 * Provides CRUD operations and search functionality with comprehensive
 * error handling and resource management.
 */
public class ProductRepository {

    /**
     * Saves a new product to the database.
     * 
     * @param product the product to save (cannot be null)
     * @throws SQLException if database operation fails
     * @throws IllegalArgumentException if product is null
     */
    public void save(Product product) throws SQLException {
        Objects.requireNonNull(product, "Product cannot be null");
        String sql = "INSERT INTO products (product_name, description, price, category, sku) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, product.getProductName());
            pstmt.setString(2, product.getDescription());
            pstmt.setDouble(3, product.getPrice());
            pstmt.setString(4, product.getCategory());
            pstmt.setString(5, product.getSku());

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Failed to insert product, no rows affected");
            }

            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    product.setProductId(generatedKeys.getInt(1));
                } else {
                    throw new SQLException("Failed to retrieve generated product ID");
                }
            }
        } catch (SQLException e) {
            throw new SQLException("Error saving product: " + e.getMessage(), e);
        }
    }

    /**
     * Retrieves a product by its ID.
     * 
     * @param productId the product ID to search for
     * @return an Optional containing the product if found, empty otherwise
     * @throws SQLException if database operation fails
     */
    public Optional<Product> findById(int productId) throws SQLException {
        String sql = "SELECT * FROM products WHERE product_id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, productId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToProduct(rs));
                }
            }
        } catch (SQLException e) {
            throw new SQLException("Error retrieving product by ID: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    /**
     * Retrieves all products from the database.
     * 
     * @return a list of all products (empty list if none found)
     * @throws SQLException if database operation fails
     */
    public List<Product> findAll() throws SQLException {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products";
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                products.add(mapResultSetToProduct(rs));
            }
        } catch (SQLException e) {
            throw new SQLException("Error retrieving all products: " + e.getMessage(), e);
        }
        return products;
    }

    /**
     * Retrieves all products in a specific category.
     * 
     * @param category the category to filter by
     * @return a list of products in the specified category
     * @throws SQLException if database operation fails
     * @throws IllegalArgumentException if category is null or empty
     */
    public List<Product> findByCategory(String category) throws SQLException {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be null or empty");
        }
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE category = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, category);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    products.add(mapResultSetToProduct(rs));
                }
            }
        } catch (SQLException e) {
            throw new SQLException("Error retrieving products by category: " + e.getMessage(), e);
        }
        return products;
    }

    /**
     * Updates an existing product.
     * 
     * @param product the product with updated information (cannot be null)
     * @throws SQLException if database operation fails
     * @throws IllegalArgumentException if product is null
     */
    public void update(Product product) throws SQLException {
        Objects.requireNonNull(product, "Product cannot be null");
        String sql = "UPDATE products SET product_name = ?, description = ?, price = ?, category = ?, sku = ? WHERE product_id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, product.getProductName());
            pstmt.setString(2, product.getDescription());
            pstmt.setDouble(3, product.getPrice());
            pstmt.setString(4, product.getCategory());
            pstmt.setString(5, product.getSku());
            pstmt.setInt(6, product.getProductId());

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Product not found with ID: " + product.getProductId());
            }
        } catch (SQLException e) {
            throw new SQLException("Error updating product: " + e.getMessage(), e);
        }
    }

    /**
     * Deletes a product by its ID.
     * 
     * @param productId the product ID to delete
     * @throws SQLException if database operation fails
     */
    public void delete(int productId) throws SQLException {
        String sql = "DELETE FROM products WHERE product_id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, productId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException("Error deleting product: " + e.getMessage(), e);
        }
    }

    /**
     * Maps a ResultSet row to a Product object.
     * 
     * @param rs the ResultSet containing product data
     * @return a Product object populated with data from the ResultSet
     * @throws SQLException if column access fails
     */
    private Product mapResultSetToProduct(ResultSet rs) throws SQLException {
        return new Product(
                rs.getInt("product_id"),
                rs.getString("product_name"),
                rs.getString("description"),
                rs.getDouble("price"),
                rs.getString("category"),
                rs.getString("sku")
        );
    }
}
