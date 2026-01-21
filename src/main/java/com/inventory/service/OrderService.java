package com.inventory.service;

import com.inventory.model.Order;
import com.inventory.repository.OrderRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * OrderService handles business logic for Order operations
 */
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService() {
        this.orderRepository = new OrderRepository();
    }

    public void createOrder(Order order) throws SQLException {
        if (order.getCustomerId() == null || order.getCustomerId().isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be empty");
        }
        if (order.getTotalAmount() < 0) {
            throw new IllegalArgumentException("Total amount cannot be negative");
        }
        orderRepository.save(order);
    }

    public Optional<Order> getOrderById(int orderId) throws SQLException {
        return orderRepository.findById(orderId);
    }

    public List<Order> getAllOrders() throws SQLException {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByCustomerId(String customerId) throws SQLException {
        if (customerId == null || customerId.isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be empty");
        }
        return orderRepository.findByCustomerId(customerId);
    }

    public List<Order> getOrdersByStatus(Order.OrderStatus status) throws SQLException {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        return orderRepository.findByStatus(status);
    }

    public void updateOrderStatus(int orderId, Order.OrderStatus newStatus) throws SQLException {
        Optional<Order> order = orderRepository.findById(orderId);
        if (order.isPresent()) {
            Order foundOrder = order.get();
            foundOrder.setStatus(newStatus);
            orderRepository.update(foundOrder);
        } else {
            throw new IllegalArgumentException("Order not found");
        }
    }

    public void updateOrder(Order order) throws SQLException {
        if (order.getOrderId() <= 0) {
            throw new IllegalArgumentException("Invalid order ID");
        }
        orderRepository.update(order);
    }

    public void deleteOrder(int orderId) throws SQLException {
        if (orderId <= 0) {
            throw new IllegalArgumentException("Invalid order ID");
        }
        orderRepository.delete(orderId);
    }
}
