package com.inventory.model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Order class represents a customer order.
 * 
 * Manages order lifecycle from creation through delivery,
 * including customer information, order status, and shipping details.
 */
public class Order {
    /**
     * Enum representing possible order statuses
     */
    public enum OrderStatus {
        PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED
    }

    private int orderId;
    private String customerId;
    private LocalDateTime orderDate;
    private OrderStatus status;
    private double totalAmount;
    private String shippingAddress;

    public Order() {
    }

    /**
     * Creates an Order with specified details.
     * 
     * @param orderId unique identifier for the order
     * @param customerId the customer ID (cannot be null or empty)
     * @param orderDate the date and time the order was placed
     * @param status the current status of the order
     * @param totalAmount the total order amount (must be non-negative)
     * @param shippingAddress the shipping address
     * @throws IllegalArgumentException if customerId is null/empty or totalAmount is negative
     */
    public Order(int orderId, String customerId, LocalDateTime orderDate, OrderStatus status, double totalAmount, String shippingAddress) {
        validateInputs(customerId, totalAmount);
        this.orderId = orderId;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.status = status;
        this.totalAmount = totalAmount;
        this.shippingAddress = shippingAddress;
    }

    /**
     * Validates order input parameters.
     * 
     * @param customerId the customer ID to validate
     * @param totalAmount the total amount to validate
     * @throws IllegalArgumentException if validation fails
     */
    private static void validateInputs(String customerId, double totalAmount) {
        if (customerId == null || customerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be null or empty");
        }
        if (totalAmount < 0) {
            throw new IllegalArgumentException("Total amount cannot be negative");
        }
    }

    // Getters and Setters
    /**
     * Gets the order ID.
     * @return the order ID
     */
    public int getOrderId() {
        return orderId;
    }

    /**
     * Sets the order ID.
     * @param orderId the order ID to set
     */
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    /**
     * Gets the customer ID.
     * @return the customer ID
     */
    public String getCustomerId() {
        return customerId;
    }

    /**
     * Sets the customer ID.
     * @param customerId the customer ID to set (cannot be null or empty)
     * @throws IllegalArgumentException if customerId is null or empty
     */
    public void setCustomerId(String customerId) {
        if (customerId == null || customerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be null or empty");
        }
        this.customerId = customerId;
    }

    /**
     * Gets the order date.
     * @return the order date
     */
    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    /**
     * Sets the order date.
     * @param orderDate the order date to set
     */
    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    /**
     * Gets the order status.
     * @return the order status
     */
    public OrderStatus getStatus() {
        return status;
    }

    /**
     * Sets the order status.
     * @param status the order status to set
     */
    public void setStatus(OrderStatus status) {
        Objects.requireNonNull(status, "Order status cannot be null");
        this.status = status;
    }

    /**
     * Gets the total amount.
     * @return the total amount
     */
    public double getTotalAmount() {
        return totalAmount;
    }

    /**
     * Sets the total amount.
     * @param totalAmount the total amount to set (must be non-negative)
     * @throws IllegalArgumentException if totalAmount is negative
     */
    public void setTotalAmount(double totalAmount) {
        if (totalAmount < 0) {
            throw new IllegalArgumentException("Total amount cannot be negative");
        }
        this.totalAmount = totalAmount;
    }

    /**
     * Gets the shipping address.
     * @return the shipping address
     */
    public String getShippingAddress() {
        return shippingAddress;
    }

    /**
     * Sets the shipping address.
     * @param shippingAddress the shipping address to set
     */
    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", customerId='" + customerId + '\'' +
                ", orderDate=" + orderDate +
                ", status=" + status +
                ", totalAmount=" + totalAmount +
                ", shippingAddress='" + shippingAddress + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return orderId == order.orderId &&
                Double.compare(order.totalAmount, totalAmount) == 0 &&
                Objects.equals(customerId, order.customerId) &&
                Objects.equals(orderDate, order.orderDate) &&
                status == order.status &&
                Objects.equals(shippingAddress, order.shippingAddress);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, customerId, orderDate, status, totalAmount, shippingAddress);
    }
}
