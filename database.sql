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
('Магазин 2', 'Астана', 'Мангилик Ел 5'),
('Магазин 3', 'Шымкент', 'Тауке хана 12'),
('Магазин 4', 'Караганда', 'Бухар жырау 48'),
('Магазин 5', 'Алматы', 'Достык 91');

INSERT INTO products (name, type, price, quantity, store_id) VALUES
('Хлеб', 'Еда', 200, 50, 1),
('Чайник', 'Техника', 10000, 5, 1),
('Молоко', 'Еда', 500, 30, 2),
('Ноутбук', 'Техника', 350000, 4, 2),
('Наушники', 'Техника', 25000, 12, 1),
('Сыр', 'Еда', 2800, 20, 1),
('Яблоки', 'Еда', 900, 60, 3),
('Утюг', 'Техника', 18000, 7, 3),
('Рис', 'Еда', 750, 80, 4),
('Телевизор', 'Техника', 220000, 3, 4),
('Шоколад', 'Еда', 650, 100, 5),
('Телефон', 'Техника', 280000, 6, 5);
