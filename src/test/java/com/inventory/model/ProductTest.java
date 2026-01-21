package com.inventory.model;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for Product model
 */
public class ProductTest {
    private Product product;

    @Before
    public void setUp() {
        product = new Product(1, "Laptop", "High-end laptop", 999.99, "Electronics", "LAP001");
    }

    @Test
    public void testProductCreation() {
        assertEquals(1, product.getProductId());
        assertEquals("Laptop", product.getProductName());
        assertEquals(999.99, product.getPrice(), 0.01);
        assertEquals("Electronics", product.getCategory());
        assertEquals("LAP001", product.getSku());
    }

    @Test
    public void testProductSettersAndGetters() {
        Product newProduct = new Product();
        newProduct.setProductId(2);
        newProduct.setProductName("Mouse");
        newProduct.setPrice(29.99);
        newProduct.setCategory("Accessories");
        newProduct.setSku("MOU001");

        assertEquals(2, newProduct.getProductId());
        assertEquals("Mouse", newProduct.getProductName());
        assertEquals(29.99, newProduct.getPrice(), 0.01);
        assertEquals("Accessories", newProduct.getCategory());
        assertEquals("MOU001", newProduct.getSku());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidProductName() {
        new Product(1, "", "Description", 100.0, "Category", "SKU123");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullProductName() {
        new Product(1, null, "Description", 100.0, "Category", "SKU123");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativePrice() {
        new Product(1, "Product", "Description", -10.0, "Category", "SKU123");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidSku() {
        new Product(1, "Product", "Description", 100.0, "Category", "");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetInvalidPrice() {
        product.setPrice(-5.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetEmptyProductName() {
        product.setProductName("");
    }

    @Test
    public void testEquality() {
        Product product2 = new Product(1, "Laptop", "High-end laptop", 999.99, "Electronics", "LAP001");
        assertEquals(product, product2);
    }

    @Test
    public void testHashCode() {
        Product product2 = new Product(1, "Laptop", "High-end laptop", 999.99, "Electronics", "LAP001");
        assertEquals(product.hashCode(), product2.hashCode());
    }

    @Test
    public void testToString() {
        String result = product.toString();
        assertTrue(result.contains("Laptop"));
        assertTrue(result.contains("LAP001"));
        assertTrue(result.contains("999.99"));
    }
}
