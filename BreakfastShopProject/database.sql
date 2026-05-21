
CREATE DATABASE breakfast_shop CHARACTER SET utf8mb4;
USE breakfast_shop;

CREATE TABLE member(
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    username VARCHAR(50),
    password VARCHAR(50),
    phone VARCHAR(30)
);

CREATE TABLE product(
    id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100),
    price DOUBLE
);

INSERT INTO product(product_name,price) VALUES
('蛋餅',35),
('奶茶',25),
('漢堡',55),
('薯條',40);
