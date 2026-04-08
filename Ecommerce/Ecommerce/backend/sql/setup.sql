CREATE DATABASE IF NOT EXISTS ecommerce_db;
USE ecommerce_db;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS products (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    category VARCHAR(255) NOT NULL,
    price DOUBLE NOT NULL,
    image TEXT,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS cart (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_cart_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_cart_product FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE,
    CONSTRAINT uq_cart_user_product UNIQUE (user_id, product_id)
);

INSERT INTO products (name, category, price, image)
SELECT 'Classic T-Shirt', 'Fashion', 799.0, 'https://images.unsplash.com/photo-1521572163474-6864f9cf17ab'
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Classic T-Shirt');

INSERT INTO products (name, category, price, image)
SELECT 'Running Shoes', 'Footwear', 2499.0, 'https://images.unsplash.com/photo-1542291026-7eec264c27ff'
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Running Shoes');

INSERT INTO products (name, category, price, image)
SELECT 'Wireless Headphones', 'Electronics', 3499.0, 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e'
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Wireless Headphones');
