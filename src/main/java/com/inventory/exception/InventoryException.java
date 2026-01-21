package com.inventory.exception;

/**
 * Custom exception for inventory-related errors
 */
public class InventoryException extends Exception {
    public InventoryException(String message) {
        super(message);
    }

    public InventoryException(String message, Throwable cause) {
        super(message, cause);
    }
}
