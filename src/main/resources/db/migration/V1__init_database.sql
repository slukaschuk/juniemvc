CREATE TABLE beer (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    version INT,
    beer_name VARCHAR(255) NOT NULL,
    beer_style VARCHAR(255),
    upc VARCHAR(255),
    quantity_on_hand INT,
    price DECIMAL(19, 2),
    created_date DATETIME(6),
    update_date DATETIME(6)
);

CREATE TABLE beer_order (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    version INT,
    customer_ref VARCHAR(255),
    payment_amount DECIMAL(19, 2),
    status VARCHAR(255),
    created_date DATETIME(6),
    update_date DATETIME(6)
);

CREATE TABLE beer_order_line (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    version INT,
    beer_order_id INT,
    beer_id INT,
    order_quantity INT,
    quantity_allocated INT,
    status VARCHAR(255),
    created_date DATETIME(6),
    update_date DATETIME(6),
    CONSTRAINT fk_beer_order FOREIGN KEY (beer_order_id) REFERENCES beer_order(id),
    CONSTRAINT fk_beer FOREIGN KEY (beer_id) REFERENCES beer(id)
);
