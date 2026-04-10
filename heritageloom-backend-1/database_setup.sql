-- ============================================================
-- HeritageLoom Database Setup Script
-- Run this in MySQL Workbench before starting the Spring Boot app
-- ============================================================

-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS heritageloom_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

-- Step 2: Select it
USE heritageloom_db;

-- ============================================================
-- The tables below are created AUTOMATICALLY by Spring Boot
-- (spring.jpa.hibernate.ddl-auto=update)
-- You only need to run the CREATE DATABASE above.
-- ============================================================

-- But if you want to create them manually, here they are:

CREATE TABLE IF NOT EXISTS users (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    name     VARCHAR(255) NOT NULL,
    email    VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role     VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS products (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    name      VARCHAR(255) NOT NULL,
    artisan   VARCHAR(255) NOT NULL,
    region    VARCHAR(255),
    price     DOUBLE NOT NULL,
    usd       DOUBLE,
    weave     VARCHAR(255),
    material  VARCHAR(255),
    color     VARCHAR(255),
    stock     INT,
    rating    DOUBLE,
    reviews   INT,
    badge     VARCHAR(100),
    img       VARCHAR(500),
    certified BOOLEAN DEFAULT FALSE,
    story     VARCHAR(1000)
);

CREATE TABLE IF NOT EXISTS orders (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT NOT NULL,
    product_id  BIGINT NOT NULL,
    quantity    INT NOT NULL,
    total_price DOUBLE NOT NULL,
    status      VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    created_at  DATETIME NOT NULL,
    FOREIGN KEY (user_id)    REFERENCES users(id),
    FOREIGN KEY (product_id) REFERENCES products(id)
);

-- ============================================================
-- Verify tables created
-- ============================================================
SHOW TABLES;
