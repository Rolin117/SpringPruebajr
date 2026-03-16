DROP DATABASE IF EXISTS PruebaSpring;
CREATE DATABASE PruebaSpring;

USE PruebaSpring;

CREATE TABLE tb_products (
	id_product INT PRIMARY KEY AUTO_INCREMENT,
    name_product VARCHAR(200) NOT NULL,
    description_product VARCHAR(500) NOT NULL,
	price_product DECIMAL(10,2) NOT NULL,
    created_date_product DATETIME
);