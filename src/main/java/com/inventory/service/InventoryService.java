package com.inventory.service;

import com.inventory.model.InventoryItem;
import com.inventory.repository.InventoryRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * InventoryService handles business logic for inventory operations
 */
public class InventoryService {
    private final InventoryRepository inventoryRepository;

    public InventoryService() {
        this.inventoryRepository = new InventoryRepository();
    }

    public void addInventoryItem(InventoryItem item) throws SQLException {
        if (item.getProduct() == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (item.getQuantity() < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        inventoryRepository.save(item);
    }

    public Optional<InventoryItem> getInventoryItemById(int itemId) throws SQLException {
        return inventoryRepository.findById(itemId);
    }

    public List<InventoryItem> getAllInventoryItems() throws SQLException {
        return inventoryRepository.findAll();
    }

    public List<InventoryItem> getLowStockItems() throws SQLException {
        return inventoryRepository.findLowStockItems();
    }

    public void updateStock(int itemId, int quantity) throws SQLException {
        Optional<InventoryItem> item = inventoryRepository.findById(itemId);
        if (item.isPresent()) {
            InventoryItem inventoryItem = item.get();
            inventoryItem.setQuantity(quantity);
            inventoryRepository.update(inventoryItem);
        } else {
            throw new IllegalArgumentException("Inventory item not found");
        }
    }

    public void addStock(int itemId, int quantity) throws SQLException {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        Optional<InventoryItem> item = inventoryRepository.findById(itemId);
        if (item.isPresent()) {
            InventoryItem inventoryItem = item.get();
            inventoryItem.addQuantity(quantity);
            inventoryRepository.update(inventoryItem);
        } else {
            throw new IllegalArgumentException("Inventory item not found");
        }
    }

    public void removeStock(int itemId, int quantity) throws SQLException {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        Optional<InventoryItem> item = inventoryRepository.findById(itemId);
        if (item.isPresent()) {
            InventoryItem inventoryItem = item.get();
            if (inventoryItem.getQuantity() < quantity) {
                throw new IllegalArgumentException("Insufficient stock available");
            }
            inventoryItem.removeQuantity(quantity);
            inventoryRepository.update(inventoryItem);
        } else {
            throw new IllegalArgumentException("Inventory item not found");
        }
    }

    public void updateInventoryItem(InventoryItem item) throws SQLException {
        if (item.getItemId() <= 0) {
            throw new IllegalArgumentException("Invalid item ID");
        }
        inventoryRepository.update(item);
    }

    public void deleteInventoryItem(int itemId) throws SQLException {
        if (itemId <= 0) {
            throw new IllegalArgumentException("Invalid item ID");
        }
        inventoryRepository.delete(itemId);
    }
}
