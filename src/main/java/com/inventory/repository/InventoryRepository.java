package com.inventory.repository;

import com.inventory.model.InventoryItem;
import com.inventory.model.Product;
import com.inventory.database.DatabaseManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * InventoryRepository handles database operations for InventoryItem
 */
public class InventoryRepository {

    public void save(InventoryItem item) throws SQLException {
        String sql = "INSERT INTO inventory (product_id, quantity, reorder_level, reorder_quantity, warehouse_location) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, item.getProduct().getProductId());
            pstmt.setInt(2, item.getQuantity());
            pstmt.setInt(3, item.getReorderLevel());
            pstmt.setInt(4, item.getReorderQuantity());
            pstmt.setString(5, item.getWarehouseLocation());

            pstmt.executeUpdate();

            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    item.setItemId(generatedKeys.getInt(1));
                }
            }
        }
    }

    public Optional<InventoryItem> findById(int itemId) throws SQLException {
        String sql = "SELECT i.*, p.* FROM inventory i JOIN products p ON i.product_id = p.product_id WHERE i.item_id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, itemId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToInventoryItem(rs));
                }
            }
        }
        return Optional.empty();
    }

    public List<InventoryItem> findAll() throws SQLException {
        List<InventoryItem> items = new ArrayList<>();
        String sql = "SELECT i.*, p.* FROM inventory i JOIN products p ON i.product_id = p.product_id";
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                items.add(mapResultSetToInventoryItem(rs));
            }
        }
        return items;
    }

    public List<InventoryItem> findLowStockItems() throws SQLException {
        List<InventoryItem> items = new ArrayList<>();
        String sql = "SELECT i.*, p.* FROM inventory i JOIN products p ON i.product_id = p.product_id WHERE i.quantity <= i.reorder_level";
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                items.add(mapResultSetToInventoryItem(rs));
            }
        }
        return items;
    }

    public void update(InventoryItem item) throws SQLException {
        String sql = "UPDATE inventory SET quantity = ?, reorder_level = ?, reorder_quantity = ?, warehouse_location = ? WHERE item_id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, item.getQuantity());
            pstmt.setInt(2, item.getReorderLevel());
            pstmt.setInt(3, item.getReorderQuantity());
            pstmt.setString(4, item.getWarehouseLocation());
            pstmt.setInt(5, item.getItemId());

            pstmt.executeUpdate();
        }
    }

    public void delete(int itemId) throws SQLException {
        String sql = "DELETE FROM inventory WHERE item_id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, itemId);
            pstmt.executeUpdate();
        }
    }

    private InventoryItem mapResultSetToInventoryItem(ResultSet rs) throws SQLException {
        Product product = new Product(
                rs.getInt("product_id"),
                rs.getString("product_name"),
                rs.getString("description"),
                rs.getDouble("price"),
                rs.getString("category"),
                rs.getString("sku")
        );

        return new InventoryItem(
                rs.getInt("item_id"),
                product,
                rs.getInt("quantity"),
                rs.getInt("reorder_level"),
                rs.getInt("reorder_quantity"),
                rs.getString("warehouse_location")
        );
    }
}
