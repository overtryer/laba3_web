CREATE TABLE games (
    id          BIGSERIAL PRIMARY KEY,
    title       VARCHAR(255)   NOT NULL,
    price       NUMERIC(10, 2) NOT NULL CHECK (price > 0),
    genre       VARCHAR(255)   NOT NULL,
    description TEXT
);

CREATE TABLE orders (
    id          BIGSERIAL PRIMARY KEY,
    created_at  TIMESTAMP      NOT NULL,
    total_price NUMERIC(12, 2) NOT NULL CHECK (total_price >= 0)
);

CREATE TABLE order_items (
    id       BIGSERIAL PRIMARY KEY,
    order_id BIGINT         NOT NULL,
    game_id  BIGINT         NOT NULL,
    title    VARCHAR(255)   NOT NULL,
    price    NUMERIC(10, 2) NOT NULL,
    quantity INT            NOT NULL CHECK (quantity > 0),
    CONSTRAINT fk_order_items_order FOREIGN KEY (order_id) REFERENCES orders (id) ON DELETE CASCADE
);

CREATE INDEX idx_order_items_order_id ON order_items (order_id);
CREATE INDEX idx_orders_created_at ON orders (created_at);