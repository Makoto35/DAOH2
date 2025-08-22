CREATE TABLE IF NOT EXISTS orders
(
    id            INT AUTO_INCREMENT PRIMARY KEY,
    date          DATE,
    customer_id   INT,
    product_name  VARCHAR(255),
    amount        INT,
    customer_name VARCHAR(255)
);