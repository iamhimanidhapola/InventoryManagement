# Inventory Management System

A comprehensive Java-based inventory management system with product tracking, stock management, and order processing capabilities.

## Features

- **Product Management**: Add, update, delete, and search products
- **Inventory Tracking**: Monitor stock levels, set reorder points, and track warehouse locations
- **Order Management**: Create orders, track order status, and manage customer orders
- **Stock Alerts**: Automatic detection of low-stock items requiring reorder
- **Reports**: View summary reports and inventory statistics
- **SQLite Database**: Persistent data storage with relational schema

## Project Structure

```
src/
├── main/java/com/inventory/
│   ├── app/InventoryApp.java          # Main application entry point
│   ├── model/                          # Data models
│   │   ├── Product.java
│   │   ├── InventoryItem.java
│   │   ├── Order.java
│   │   └── OrderItem.java
│   ├── database/
│   │   └── DatabaseManager.java        # Database initialization and connection
│   ├── repository/                     # Data access layer
│   │   ├── ProductRepository.java
│   │   ├── InventoryRepository.java
│   │   └── OrderRepository.java
│   └── service/                        # Business logic layer
│       ├── ProductService.java
│       ├── InventoryService.java
│       └── OrderService.java
└── test/java/com/inventory/
    └── model/                          # Unit tests
        ├── ProductTest.java
        └── InventoryItemTest.java
```

## Prerequisites

- Java 11 or higher
- Maven 3.6.0 or higher

## Installation

1. Clone or download the project
2. Navigate to the project directory:
   ```
   cd InventoryManagement
   ```
3. Build the project using Maven:
   ```
   mvn clean package
   ```

## Running the Application

To start the application:

```
mvn exec:java -Dexec.mainClass="com.inventory.app.InventoryApp"
```

Or directly run the JAR file after building:

```
java -jar target/inventory-management-1.0.0.jar
```

## Usage

The application provides a menu-driven interface with the following options:

### 1. Product Management
- Add new products with details (name, description, price, category, SKU)
- View all products
- Search for specific products
- Update product information
- Delete products

### 2. Inventory Management
- Add inventory items linked to products
- View all inventory items
- Add/remove stock quantities
- View low stock alerts
- Set reorder levels

### 3. Order Management
- Create new customer orders
- View all orders
- Filter orders by customer
- Update order status (PENDING → PROCESSING → SHIPPED → DELIVERED)
- Cancel orders

### 4. Reports
- View product count
- Total inventory items
- Low stock items count
- Total orders
- Pending orders

## Database Schema

The system uses SQLite with the following tables:

- **products**: Stores product information
- **inventory**: Tracks stock quantities and locations
- **orders**: Records customer orders
- **order_items**: Details of items in each order

## Dependencies

- **sqlite-jdbc** (3.44.0.0): SQLite JDBC driver for database connectivity
- **slf4j**: Logging framework
- **JUnit** (4.13.2): Unit testing framework

## API Endpoints (Service Layer)

### ProductService
- `addProduct(Product)`: Add a new product
- `getProductById(int)`: Retrieve product by ID
- `getAllProducts()`: Get all products
- `getProductsByCategory(String)`: Filter products by category
- `updateProduct(Product)`: Update product information
- `deleteProduct(int)`: Delete a product

### InventoryService
- `addInventoryItem(InventoryItem)`: Create inventory record
- `addStock(int, int)`: Increase stock quantity
- `removeStock(int, int)`: Decrease stock quantity
- `getLowStockItems()`: Get items below reorder level
- `updateStock(int, int)`: Set exact quantity

### OrderService
- `createOrder(Order)`: Create new order
- `getOrderById(int)`: Retrieve order details
- `getAllOrders()`: Get all orders
- `getOrdersByCustomerId(String)`: Filter by customer
- `getOrdersByStatus(OrderStatus)`: Filter by order status
- `updateOrderStatus(int, OrderStatus)`: Change order status

## Testing

Run unit tests using Maven:

```
mvn test
```

## License

This project is provided as-is for educational and commercial use.

## Support

For issues or feature requests, please refer to the project documentation or contact the development team.
