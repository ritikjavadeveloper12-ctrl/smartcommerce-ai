
CREATE TABLE categories (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            name VARCHAR(100) NOT NULL UNIQUE,
                            description VARCHAR(255)
);

CREATE TABLE products (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          sku VARCHAR(100) NOT NULL UNIQUE,
                          name VARCHAR(150) NOT NULL,
                          description TEXT,
                          price DECIMAL(12, 2) NOT NULL,
                          category_id BIGINT NOT NULL,
                          active BOOLEAN NOT NULL DEFAULT TRUE,

                          created_at TIMESTAMP NOT NULL
                                                  DEFAULT CURRENT_TIMESTAMP,

                          updated_at TIMESTAMP NOT NULL
                                                  DEFAULT CURRENT_TIMESTAMP
                              ON UPDATE CURRENT_TIMESTAMP,

                          CONSTRAINT fk_product_category
                              FOREIGN KEY (category_id)
                                  REFERENCES categories(id),

                          CONSTRAINT chk_product_price
                              CHECK (price >= 0)
);

CREATE INDEX idx_product_name
    ON products(name);

CREATE INDEX idx_product_category
    ON products(category_id);
