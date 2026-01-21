package com.inventory.app;

import com.inventory.database.DatabaseManager;
import com.inventory.model.Order;
import com.inventory.model.Product;
import com.inventory.model.InventoryItem;
import com.inventory.service.ProductService;
import com.inventory.service.InventoryService;
import com.inventory.service.OrderService;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * InventoryApp is the main entry point for the Inventory Management System
 */
public class InventoryApp {
    private ProductService productService;
    private InventoryService inventoryService;
    private OrderService orderService;
    private Scanner scanner;

    public InventoryApp() {
        this.productService = new ProductService();
        this.inventoryService = new InventoryService();
        this.orderService = new OrderService();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        DatabaseManager.initializeDatabase();
        InventoryApp app = new InventoryApp();
        app.run();
    }

    public void run() {
        boolean running = true;
        while (running) {
            displayMainMenu();
            try {
                String choice = scanner.nextLine().trim().toUpperCase();
                
                switch (choice) {
                    case "1":
                        productMenu();
                        break;
                    case "2":
                        inventoryMenu();
                        break;
                    case "3":
                        orderMenu();
                        break;
                    case "4":
                        displayReports();
                        break;
                    case "5":
                        running = false;
                        System.out.println("Thank you for using Inventory Management System!");
                        DatabaseManager.closeConnection();
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter 1-5.");
                }
            } catch (SQLException e) {
                System.err.println("Database error: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("An unexpected error occurred: " + e.getMessage());
            }
        }
    }

    private void displayMainMenu() {
        System.out.println("\n========== INVENTORY MANAGEMENT SYSTEM ==========");
        System.out.println("1. Product Management");
        System.out.println("2. Inventory Management");
        System.out.println("3. Order Management");
        System.out.println("4. Reports");
        System.out.println("5. Exit");
        System.out.print("Select an option: ");
    }

    private void productMenu() throws SQLException {
        boolean running = true;
        while (running) {
            System.out.println("\n===== PRODUCT MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Back to Main Menu");
            System.out.print("Select an option: ");
            
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    addProduct();
                    break;
                case "2":
                    viewAllProducts();
                    break;
                case "3":
                    searchProduct();
                    break;
                case "4":
                    updateProduct();
                    break;
                case "5":
                    deleteProduct();
                    break;
                case "6":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void inventoryMenu() throws SQLException {
        boolean running = true;
        while (running) {
            System.out.println("\n===== INVENTORY MANAGEMENT =====");
            System.out.println("1. Add Inventory Item");
            System.out.println("2. View All Items");
            System.out.println("3. Add Stock");
            System.out.println("4. Remove Stock");
            System.out.println("5. View Low Stock Items");
            System.out.println("6. Back to Main Menu");
            System.out.print("Select an option: ");
            
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    addInventoryItem();
                    break;
                case "2":
                    viewAllInventoryItems();
                    break;
                case "3":
                    addStock();
                    break;
                case "4":
                    removeStock();
                    break;
                case "5":
                    viewLowStockItems();
                    break;
                case "6":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void orderMenu() throws SQLException {
        boolean running = true;
        while (running) {
            System.out.println("\n===== ORDER MANAGEMENT =====");
            System.out.println("1. Create Order");
            System.out.println("2. View All Orders");
            System.out.println("3. View Orders by Customer");
            System.out.println("4. Update Order Status");
            System.out.println("5. Back to Main Menu");
            System.out.print("Select an option: ");
            
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    createOrder();
                    break;
                case "2":
                    viewAllOrders();
                    break;
                case "3":
                    viewOrdersByCustomer();
                    break;
                case "4":
                    updateOrderStatus();
                    break;
                case "5":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void addProduct() throws SQLException {
        try {
            System.out.print("Enter product name: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Product name cannot be empty.");
                return;
            }
            
            System.out.print("Enter description: ");
            String description = scanner.nextLine().trim();
            
            System.out.print("Enter price: ");
            String priceInput = scanner.nextLine().trim();
            double price;
            try {
                price = Double.parseDouble(priceInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid price format. Please enter a valid number.");
                return;
            }
            
            System.out.print("Enter category: ");
            String category = scanner.nextLine().trim();
            
            System.out.print("Enter SKU: ");
            String sku = scanner.nextLine().trim();
            if (sku.isEmpty()) {
                System.out.println("SKU cannot be empty.");
                return;
            }

            Product product = new Product(0, name, description, price, category, sku);
            productService.addProduct(product);
            System.out.println("✓ Product added successfully! ID: " + product.getProductId());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewAllProducts() throws SQLException {
        List<Product> products = productService.getAllProducts();
        if (products.isEmpty()) {
            System.out.println("No products found.");
        } else {
            System.out.println("\n===== ALL PRODUCTS =====");
            for (Product product : products) {
                System.out.println(product);
            }
        }
    }

    private void searchProduct() throws SQLException {
        try {
            System.out.print("Enter product ID: ");
            String idInput = scanner.nextLine().trim();
            int productId = Integer.parseInt(idInput);
            Optional<Product> product = productService.getProductById(productId);
            if (product.isPresent()) {
                System.out.println(product.get());
            } else {
                System.out.println("Product not found with ID: " + productId);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid product ID format. Please enter a valid number.");
        }
    }

    private void updateProduct() throws SQLException {
        try {
            System.out.print("Enter product ID to update: ");
            String idInput = scanner.nextLine().trim();
            int productId = Integer.parseInt(idInput);
            Optional<Product> product = productService.getProductById(productId);
            
            if (product.isPresent()) {
                Product p = product.get();
                System.out.print("Enter new product name (current: " + p.getProductName() + "): ");
                String newName = scanner.nextLine().trim();
                if (!newName.isEmpty()) {
                    p.setProductName(newName);
                }
                
                System.out.print("Enter new price (current: " + p.getPrice() + "): ");
                String priceInput = scanner.nextLine().trim();
                if (!priceInput.isEmpty()) {
                    try {
                        double newPrice = Double.parseDouble(priceInput);
                        p.setPrice(newPrice);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid price format. Price not updated.");
                    }
                }
                
                productService.updateProduct(p);
                System.out.println("✓ Product updated successfully!");
            } else {
                System.out.println("Product not found with ID: " + productId);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input format.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void deleteProduct() throws SQLException {
        try {
            System.out.print("Enter product ID to delete: ");
            String idInput = scanner.nextLine().trim();
            int productId = Integer.parseInt(idInput);
            System.out.print("Are you sure you want to delete this product? (yes/no): ");
            String confirm = scanner.nextLine().trim().toLowerCase();
            
            if ("yes".equals(confirm) || "y".equals(confirm)) {
                productService.deleteProduct(productId);
                System.out.println("✓ Product deleted successfully!");
            } else {
                System.out.println("Delete cancelled.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid product ID format.");
        }
    }

    private void addInventoryItem() throws SQLException {
        System.out.print("Enter product ID: ");
        int productId = Integer.parseInt(scanner.nextLine());
        Optional<Product> product = productService.getProductById(productId);
        
        if (product.isPresent()) {
            System.out.print("Enter quantity: ");
            int quantity = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter reorder level: ");
            int reorderLevel = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter reorder quantity: ");
            int reorderQuantity = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter warehouse location: ");
            String location = scanner.nextLine();
            
            InventoryItem item = new InventoryItem(0, product.get(), quantity, reorderLevel, reorderQuantity, location);
            inventoryService.addInventoryItem(item);
            System.out.println("Inventory item added successfully! Item ID: " + item.getItemId());
        } else {
            System.out.println("Product not found.");
        }
    }

    private void viewAllInventoryItems() throws SQLException {
        List<InventoryItem> items = inventoryService.getAllInventoryItems();
        if (items.isEmpty()) {
            System.out.println("No inventory items found.");
        } else {
            System.out.println("\n===== ALL INVENTORY ITEMS =====");
            for (InventoryItem item : items) {
                System.out.println(item);
            }
        }
    }

    private void addStock() throws SQLException {
        try {
            System.out.print("Enter item ID: ");
            String itemIdInput = scanner.nextLine().trim();
            int itemId = Integer.parseInt(itemIdInput);
            System.out.print("Enter quantity to add: ");
            String quantityInput = scanner.nextLine().trim();
            int quantity = Integer.parseInt(quantityInput);
            
            inventoryService.addStock(itemId, quantity);
            System.out.println("✓ Stock added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input format. Please enter valid numbers.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void removeStock() throws SQLException {
        try {
            System.out.print("Enter item ID: ");
            String itemIdInput = scanner.nextLine().trim();
            int itemId = Integer.parseInt(itemIdInput);
            System.out.print("Enter quantity to remove: ");
            String quantityInput = scanner.nextLine().trim();
            int quantity = Integer.parseInt(quantityInput);
            
            inventoryService.removeStock(itemId, quantity);
            System.out.println("✓ Stock removed successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input format. Please enter valid numbers.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewLowStockItems() throws SQLException {
        List<InventoryItem> items = inventoryService.getLowStockItems();
        if (items.isEmpty()) {
            System.out.println("No low stock items.");
        } else {
            System.out.println("\n===== LOW STOCK ITEMS =====");
            for (InventoryItem item : items) {
                System.out.println(item);
            }
        }
    }

    private void createOrder() throws SQLException {
        try {
            System.out.print("Enter customer ID: ");
            String customerId = scanner.nextLine().trim();
            if (customerId.isEmpty()) {
                System.out.println("Customer ID cannot be empty.");
                return;
            }
            
            System.out.print("Enter total amount: ");
            String amountInput = scanner.nextLine().trim();
            double totalAmount;
            try {
                totalAmount = Double.parseDouble(amountInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount format.");
                return;
            }
            
            System.out.print("Enter shipping address: ");
            String address = scanner.nextLine().trim();
            
            Order order = new Order(0, customerId, LocalDateTime.now(), Order.OrderStatus.PENDING, totalAmount, address);
            orderService.createOrder(order);
            System.out.println("✓ Order created successfully! Order ID: " + order.getOrderId());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewAllOrders() throws SQLException {
        List<Order> orders = orderService.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
        } else {
            System.out.println("\n===== ALL ORDERS =====");
            for (Order order : orders) {
                System.out.println(order);
            }
        }
    }

    private void viewOrdersByCustomer() throws SQLException {
        System.out.print("Enter customer ID: ");
        String customerId = scanner.nextLine();
        List<Order> orders = orderService.getOrdersByCustomerId(customerId);
        
        if (orders.isEmpty()) {
            System.out.println("No orders found for this customer.");
        } else {
            System.out.println("\n===== ORDERS FOR CUSTOMER " + customerId + " =====");
            for (Order order : orders) {
                System.out.println(order);
            }
        }
    }

    private void updateOrderStatus() throws SQLException {
        try {
            System.out.print("Enter order ID: ");
            String orderIdInput = scanner.nextLine().trim();
            int orderId = Integer.parseInt(orderIdInput);
            
            System.out.println("Select new status:");
            System.out.println("1. PENDING");
            System.out.println("2. PROCESSING");
            System.out.println("3. SHIPPED");
            System.out.println("4. DELIVERED");
            System.out.println("5. CANCELLED");
            System.out.print("Select status: ");
            
            String statusChoice = scanner.nextLine().trim();
            Order.OrderStatus status = switch (statusChoice) {
                case "1" -> Order.OrderStatus.PENDING;
                case "2" -> Order.OrderStatus.PROCESSING;
                case "3" -> Order.OrderStatus.SHIPPED;
                case "4" -> Order.OrderStatus.DELIVERED;
                case "5" -> Order.OrderStatus.CANCELLED;
                default -> {
                    System.out.println("Invalid status selection.");
                    yield null;
                }
            };
            
            if (status != null) {
                orderService.updateOrderStatus(orderId, status);
                System.out.println("✓ Order status updated successfully!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input format.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void displayReports() throws SQLException {
        System.out.println("\n===== REPORTS =====");
        System.out.println("1. Total Products: " + productService.getAllProducts().size());
        System.out.println("2. Total Inventory Items: " + inventoryService.getAllInventoryItems().size());
        System.out.println("3. Low Stock Items: " + inventoryService.getLowStockItems().size());
        System.out.println("4. Total Orders: " + orderService.getAllOrders().size());
        
        List<Order> pendingOrders = orderService.getOrdersByStatus(Order.OrderStatus.PENDING);
        System.out.println("5. Pending Orders: " + pendingOrders.size());
    }
}
