CREATE DATABASE IF NOT EXISTS store;

USE store;

CREATE TABLE IF NOT EXISTS products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    price INT NOT NULL
);

INSERT INTO products (name, price) VALUES
('Laptop', 75000),
('Phone', 45000),
('Keyboard', 2500),
('Mouse', 2000),
('Camera', 15000),
('Monitor', 13000);