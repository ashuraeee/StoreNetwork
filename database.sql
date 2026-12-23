CREATE DATABASE store_network;
USE store_network;

CREATE TABLE stores (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    city VARCHAR(50) NOT NULL,
    street VARCHAR(100) NOT NULL
);

CREATE TABLE products (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    type VARCHAR(20) NOT NULL,
    price DOUBLE NOT NULL,
    quantity INT NOT NULL,
    store_id INT NOT NULL,
    FOREIGN KEY (store_id) REFERENCES stores(id)
);

INSERT INTO stores (name, city, street) VALUES
('Магазин 1', 'Алматы', 'Абая 10'),
('Магазин 2', 'Астана', 'Мангилик Ел 5');

INSERT INTO products (name, type, price, quantity, store_id) VALUES
('Хлеб', 'Еда', 200, 50, 1),
('Чайник', 'Техника', 10000, 5, 1),
('Молоко', 'Еда', 500, 30, 2);
