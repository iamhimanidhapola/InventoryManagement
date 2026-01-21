package com.inventory.model;

import org.junit.Test;
import static org.junit.Assert.*;

public class InventoryItemTest {

    @Test
    public void testInventoryItemCreation() {
        Product product = new Product(1, "Keyboard", "Mechanical Keyboard", 89.99, "Accessories", "KEY001");
        InventoryItem item = new InventoryItem(1, product, 50, 10, 20, "Warehouse A");

        assertEquals(1, item.getItemId());
        assertEquals(50, item.getQuantity());
        assertEquals(10, item.getReorderLevel());
    }

    @Test
    public void testNeedsReorder() {
        Product product = new Product(1, "Keyboard", "Mechanical Keyboard", 89.99, "Accessories", "KEY001");
        InventoryItem item = new InventoryItem(1, product, 5, 10, 20, "Warehouse A");

        assertTrue(item.needsReorder());
    }

    @Test
    public void testAddQuantity() {
        Product product = new Product(1, "Keyboard", "Mechanical Keyboard", 89.99, "Accessories", "KEY001");
        InventoryItem item = new InventoryItem(1, product, 50, 10, 20, "Warehouse A");

        item.addQuantity(10);
        assertEquals(60, item.getQuantity());
    }

    @Test
    public void testRemoveQuantity() {
        Product product = new Product(1, "Keyboard", "Mechanical Keyboard", 89.99, "Accessories", "KEY001");
        InventoryItem item = new InventoryItem(1, product, 50, 10, 20, "Warehouse A");

        item.removeQuantity(10);
        assertEquals(40, item.getQuantity());
    }
}
