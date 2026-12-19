CREATE TABLE orders (
    id            UUID           PRIMARY KEY,
    customer_id   VARCHAR(64)    NOT NULL,
    status        VARCHAR(20)    NOT NULL,
    total_amount  NUMERIC(12,2)  NOT NULL,
    version       BIGINT         NOT NULL DEFAULT 0,
    created_at    TIMESTAMPTZ    NOT NULL,
    updated_at    TIMESTAMPTZ    NOT NULL,
    CONSTRAINT chk_orders_status
        CHECK (status IN ('PENDING','CONFIRMED','CANCELLED'))
);

CREATE TABLE order_items (
    id          UUID           PRIMARY KEY,
    order_id    UUID           NOT NULL REFERENCES orders(id),
    product_id  VARCHAR(64)    NOT NULL,
    quantity    INTEGER        NOT NULL CHECK (quantity > 0),
    unit_price  NUMERIC(12,2)  NOT NULL CHECK (unit_price >= 0)
);

CREATE INDEX idx_orders_status ON orders(status);
CREATE INDEX idx_order_items_order_id ON order_items(order_id);