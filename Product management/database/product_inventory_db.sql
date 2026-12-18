
-- Tech Forge Academy - Spring Boot Product Inventory Management
-- MySQL 8.0+

CREATE DATABASE IF NOT EXISTS product_inventory_db;

USE product_inventory_db;

-- Drop existing table if it exists
DROP TABLE IF EXISTS products;

-- Create products table
CREATE TABLE products (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    price DOUBLE NOT NULL,
    quantity INT NOT NULL,
    category VARCHAR(100) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,

    PRIMARY KEY (id),

    CONSTRAINT chk_product_price
    CHECK (price > 0),

    CONSTRAINT chk_product_quantity
    CHECK (quantity >= 0)
);

-- Insert sample product records
INSERT INTO products
(name, description, price, quantity, category, active)
VALUES
('Laptop', 'Dell Inspiron Laptop', 55000.00, 10, 'Electronics', TRUE),
('Mobile', 'Samsung Galaxy Smartphone', 25000.00, 15, 'Electronics', TRUE),
('Keyboard', 'Mechanical RGB Keyboard', 2500.00, 20, 'Accessories', TRUE),
('Mouse', 'Wireless Optical Mouse', 800.00, 30, 'Accessories', TRUE),
('Chair', 'Office Revolving Chair', 4500.00, 12, 'Furniture', TRUE),
('Table', 'Wooden Office Table', 7000.00, 8, 'Furniture', TRUE),
('Headphones', 'Bluetooth Headphones', 1800.00, 25, 'Electronics', TRUE),
('Notebook', 'A4 Ruled Notebook', 100.00, 50, 'Stationery', TRUE),
('Pen', 'Blue Ball Pen', 10.00, 100, 'Stationery', TRUE),
('Monitor', '24 Inch LED Monitor', 12000.00, 7, 'Electronics', TRUE);

-- Display all products
SELECT * FROM products ORDER BY id;
