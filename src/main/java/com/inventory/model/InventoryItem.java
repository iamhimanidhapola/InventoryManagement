package com.inventory.model;

import java.util.Objects;

/**
 * InventoryItem class represents an item in the inventory with quantity tracking.
 * 
 * Manages stock levels, reorder thresholds, and warehouse location information
 * for inventory control and automated reordering.
 */
public class InventoryItem {
    private static final int MIN_QUANTITY = 0;
    private static final int MIN_REORDER_LEVEL = 0;
    
    private int itemId;
    private Product product;
    private int quantity;
    private int reorderLevel;
    private int reorderQuantity;
    private String warehouseLocation;

    public InventoryItem() {
    }

    /**
     * Creates an InventoryItem with specified details.
     * 
     * @param itemId unique identifier for the inventory item
     * @param product the product associated with this inventory item (cannot be null)
     * @param quantity current stock quantity (must be non-negative)
     * @param reorderLevel the minimum quantity before reordering is triggered
     * @param reorderQuantity the quantity to order when stock falls below reorder level
     * @param warehouseLocation the physical location in warehouse
     * @throws IllegalArgumentException if product is null or quantity is negative
     */
    public InventoryItem(int itemId, Product product, int quantity, int reorderLevel, int reorderQuantity, String warehouseLocation) {
        validateInputs(product, quantity);
        this.itemId = itemId;
        this.product = product;
        this.quantity = quantity;
        this.reorderLevel = reorderLevel;
        this.reorderQuantity = reorderQuantity;
        this.warehouseLocation = warehouseLocation;
    }

    /**
     * Validates inventory item input parameters.
     * 
     * @param product the product to validate
     * @param quantity the quantity to validate
     * @throws IllegalArgumentException if validation fails
     */
    private static void validateInputs(Product product, int quantity) {
        Objects.requireNonNull(product, "Product cannot be null");
        if (quantity < MIN_QUANTITY) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
    }

    // Getters and Setters
    /**
     * Gets the item ID.
     * @return the item ID
     */
    public int getItemId() {
        return itemId;
    }

    /**
     * Sets the item ID.
     * @param itemId the item ID to set
     */
    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    /**
     * Gets the associated product.
     * @return the product
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Sets the associated product.
     * @param product the product to set (cannot be null)
     * @throws NullPointerException if product is null
     */
    public void setProduct(Product product) {
        this.product = Objects.requireNonNull(product, "Product cannot be null");
    }

    /**
     * Gets the current quantity.
     * @return the quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity.
     * @param quantity the quantity to set (must be non-negative)
     * @throws IllegalArgumentException if quantity is negative
     */
    public void setQuantity(int quantity) {
        if (quantity < MIN_QUANTITY) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.quantity = quantity;
    }

    /**
     * Gets the reorder level.
     * @return the reorder level
     */
    public int getReorderLevel() {
        return reorderLevel;
    }

    /**
     * Sets the reorder level.
     * @param reorderLevel the reorder level to set
     */
    public void setReorderLevel(int reorderLevel) {
        if (reorderLevel < MIN_REORDER_LEVEL) {
            throw new IllegalArgumentException("Reorder level cannot be negative");
        }
        this.reorderLevel = reorderLevel;
    }

    /**
     * Gets the reorder quantity.
     * @return the reorder quantity
     */
    public int getReorderQuantity() {
        return reorderQuantity;
    }

    /**
     * Sets the reorder quantity.
     * @param reorderQuantity the reorder quantity to set
     */
    public void setReorderQuantity(int reorderQuantity) {
        if (reorderQuantity < MIN_REORDER_LEVEL) {
            throw new IllegalArgumentException("Reorder quantity cannot be negative");
        }
        this.reorderQuantity = reorderQuantity;
    }

    /**
     * Gets the warehouse location.
     * @return the warehouse location
     */
    public String getWarehouseLocation() {
        return warehouseLocation;
    }

    /**
     * Sets the warehouse location.
     * @param warehouseLocation the warehouse location to set
     */
    public void setWarehouseLocation(String warehouseLocation) {
        this.warehouseLocation = warehouseLocation;
    }

    /**
     * Checks if the item needs to be reordered.
     * @return true if quantity is at or below reorder level, false otherwise
     */
    public boolean needsReorder() {
        return quantity <= reorderLevel;
    }

    /**
     * Adds quantity to the current stock.
     * @param amount the amount to add (must be positive)
     * @throws IllegalArgumentException if amount is not positive
     */
    public void addQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.quantity += amount;
    }

    /**
     * Removes quantity from the current stock.
     * @param amount the amount to remove (must be positive and not exceed current quantity)
     * @throws IllegalArgumentException if amount is invalid or exceeds stock
     */
    public void removeQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > quantity) {
            throw new IllegalArgumentException("Cannot remove more than available quantity. Available: " + quantity + ", Requested: " + amount);
        }
        this.quantity -= amount;
    }

    @Override
    public String toString() {
        return "InventoryItem{" +
                "itemId=" + itemId +
                ", product='" + (product != null ? product.getProductName() : "null") + '\'' +
                ", quantity=" + quantity +
                ", reorderLevel=" + reorderLevel +
                ", warehouseLocation='" + warehouseLocation + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        InventoryItem that = (InventoryItem) o;
        return itemId == that.itemId &&
                quantity == that.quantity &&
                reorderLevel == that.reorderLevel &&
                reorderQuantity == that.reorderQuantity &&
                Objects.equals(product, that.product) &&
                Objects.equals(warehouseLocation, that.warehouseLocation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemId, product, quantity, reorderLevel, reorderQuantity, warehouseLocation);
    }
