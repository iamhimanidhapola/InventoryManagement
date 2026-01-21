package com.inventory.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Objects;

/**
 * DatabaseManager handles database initialization, connection management, and schema creation.
 * 
 * Provides centralized access to database connections and ensures proper resource management
 * through singleton pattern and connection pooling.
 */
public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:inventory.db";
    private static final String DRIVER_CLASS = "org.sqlite.JDBC";
    private static Connection connection;

    static {
        try {
            Class.forName(DRIVER_CLASS);
        } catch (ClassNotFoundException e) {
            System.err.println("SQLite JDBC driver not found! Please add sqlite-jdbc dependency.");
            throw new RuntimeException("Failed to load SQLite JDBC driver", e);
        }
    }

    /**
     * Gets or creates a database connection.
     * 
     * @return the database connection
     * @throws SQLException if connection cannot be established
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                connection = DriverManager.getConnection(DB_URL);
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                System.err.println("Failed to establish database connection: " + e.getMessage());
                throw new SQLException("Database connection failed", e);
            }
        }
        return connection;
    }

    /**
     * Initializes the database schema with all required tables.
     * Creates tables only if they don't already exist.
     */
    public static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Create Products table
            stmt.execute("CREATE TABLE IF NOT EXISTS products (" +
                    "product_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "product_name TEXT NOT NULL," +
                    "description TEXT," +
                    "price REAL NOT NULL," +
                    "category TEXT," +
                    "sku TEXT UNIQUE NOT NULL" +
                    ")");

            // Create Inventory table
            stmt.execute("CREATE TABLE IF NOT EXISTS inventory (" +
                    "item_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "product_id INTEGER NOT NULL," +
                    "quantity INTEGER NOT NULL DEFAULT 0," +
                    "reorder_level INTEGER DEFAULT 0," +
                    "reorder_quantity INTEGER DEFAULT 0," +
                    "warehouse_location TEXT," +
                    "FOREIGN KEY(product_id) REFERENCES products(product_id) ON DELETE CASCADE" +
                    ")");

            // Create Orders table
            stmt.execute("CREATE TABLE IF NOT EXISTS orders (" +
                    "order_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "customer_id TEXT NOT NULL," +
                    "order_date DATETIME DEFAULT CURRENT_TIMESTAMP," +
                    "status TEXT DEFAULT 'PENDING'," +
                    "total_amount REAL DEFAULT 0," +
                    "shipping_address TEXT" +
                    ")");

            // Create Order Items table
            stmt.execute("CREATE TABLE IF NOT EXISTS order_items (" +
                    "order_item_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "order_id INTEGER NOT NULL," +
                    "product_id INTEGER NOT NULL," +
                    "quantity INTEGER NOT NULL," +
                    "unit_price REAL NOT NULL," +
                    "FOREIGN KEY(order_id) REFERENCES orders(order_id) ON DELETE CASCADE," +
                    "FOREIGN KEY(product_id) REFERENCES products(product_id) ON DELETE CASCADE" +
                    ")");

            System.out.println("Database initialized successfully!");
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
            throw new RuntimeException("Database initialization failed", e);
        }
    }

    /**
     * Closes the database connection safely.
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                connection = null;
            }
        } catch (SQLException e) {
            System.err.println("Error closing database connection: " + e.getMessage());
        }
    }

    /**
     * Checks if the database connection is active.
     * 
     * @return true if connection is active and not closed, false otherwise
     */
    public static boolean isConnected() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}
