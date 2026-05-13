-- eCommerce Monolith Database Schema
-- Este schema intencional mezcla todos los dominios en una sola base de datos
-- para ilustrar los problemas del monolito

-- ═══════════════════════════ CATALOG DOMAIN ═══════════════════════════
CREATE TABLE IF NOT EXISTS categories (
    id          VARCHAR(36) PRIMARY KEY DEFAULT gen_random_uuid()::VARCHAR,
    name        VARCHAR(100) NOT NULL,
    description TEXT,
    created_at  TIMESTAMP DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS products (
    id             VARCHAR(36) PRIMARY KEY DEFAULT gen_random_uuid()::VARCHAR,
    name           VARCHAR(200) NOT NULL,
    description    TEXT,
    price          DECIMAL(10,2) NOT NULL,
    stock_quantity INTEGER NOT NULL DEFAULT 0,
    category_id    VARCHAR(36) REFERENCES categories(id),
    sku            VARCHAR(50) UNIQUE NOT NULL,
    active         BOOLEAN DEFAULT TRUE,
    created_at     TIMESTAMP DEFAULT NOW(),
    updated_at     TIMESTAMP DEFAULT NOW()
);

-- ═══════════════════════════ USER DOMAIN ═══════════════════════════
CREATE TABLE IF NOT EXISTS customers (
    id         VARCHAR(36) PRIMARY KEY DEFAULT gen_random_uuid()::VARCHAR,
    email      VARCHAR(200) UNIQUE NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name  VARCHAR(100) NOT NULL,
    phone      VARCHAR(20),
    created_at TIMESTAMP DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS addresses (
    id          VARCHAR(36) PRIMARY KEY DEFAULT gen_random_uuid()::VARCHAR,
    customer_id VARCHAR(36) REFERENCES customers(id),
    street      VARCHAR(200) NOT NULL,
    city        VARCHAR(100) NOT NULL,
    state       VARCHAR(100),
    zip_code    VARCHAR(20) NOT NULL,
    country     VARCHAR(50) NOT NULL DEFAULT 'MX',
    is_default  BOOLEAN DEFAULT FALSE
);

-- ═══════════════════════════ ORDER DOMAIN ═══════════════════════════
CREATE TABLE IF NOT EXISTS orders (
    id                 VARCHAR(36) PRIMARY KEY DEFAULT gen_random_uuid()::VARCHAR,
    customer_id        VARCHAR(36) REFERENCES customers(id),
    status             VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    total_amount       DECIMAL(10,2) NOT NULL,
    shipping_address_id VARCHAR(36) REFERENCES addresses(id),
    created_at         TIMESTAMP DEFAULT NOW(),
    updated_at         TIMESTAMP DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS order_items (
    id          VARCHAR(36) PRIMARY KEY DEFAULT gen_random_uuid()::VARCHAR,
    order_id    VARCHAR(36) REFERENCES orders(id),
    product_id  VARCHAR(36) REFERENCES products(id),
    product_name VARCHAR(200) NOT NULL,  -- Snapshot del nombre en el momento de la orden
    unit_price  DECIMAL(10,2) NOT NULL,  -- Snapshot del precio en el momento de la orden
    quantity    INTEGER NOT NULL,
    subtotal    DECIMAL(10,2) NOT NULL
);

-- ═══════════════════════════ PAYMENT DOMAIN ═══════════════════════════
-- Tabla gestionada por payment-service (Módulo 4)
-- Nota: payment-service usa ddl-auto=update, así que Hibernate la crea/actualiza
CREATE TABLE IF NOT EXISTS payments (
    id              VARCHAR(36) PRIMARY KEY,
    order_id        VARCHAR(36) NOT NULL,   -- Referencia externa (sin FK cross-service)
    amount          DECIMAL(12,2) NOT NULL,
    status          VARCHAR(50) NOT NULL DEFAULT 'PENDING',  -- PENDING, APPROVED, FAILED
    transaction_id  VARCHAR(200),           -- ID del proveedor externo (simulado en Lab)
    failure_reason  VARCHAR(500),           -- Motivo de rechazo si status = FAILED
    created_at      TIMESTAMP DEFAULT NOW(),
    updated_at      TIMESTAMP DEFAULT NOW()
);

-- ═══════════════════════════ SEED DATA ═══════════════════════════
INSERT INTO categories (id, name, description) VALUES
    ('cat-1', 'Electronics', 'Electronic devices and accessories'),
    ('cat-2', 'Books', 'Physical and digital books'),
    ('cat-3', 'Clothing', 'Apparel and accessories');

INSERT INTO products (id, name, description, price, stock_quantity, category_id, sku) VALUES
    ('prod-1', 'Laptop Pro 15', 'High-performance laptop for developers', 1299.99, 50, 'cat-1', 'LAP-PRO-15'),
    ('prod-2', 'Building Microservices', 'Sam Newman - O''Reilly 2021', 55.00, 100, 'cat-2', 'BOOK-MSVC-001'),
    ('prod-3', 'Mechanical Keyboard', 'Cherry MX Brown switches', 129.99, 75, 'cat-1', 'KB-MX-BROWN'),
    ('prod-4', 'Domain-Driven Design', 'Eric Evans - Addison-Wesley', 65.00, 80, 'cat-2', 'BOOK-DDD-001');

INSERT INTO customers (id, email, first_name, last_name) VALUES
    ('cust-1', 'juan.dev@example.com', 'Juan', 'García'),
    ('cust-2', 'maria.arch@example.com', 'María', 'López');

INSERT INTO addresses (id, customer_id, street, city, zip_code, country, is_default) VALUES
    ('addr-1', 'cust-1', 'Av. Reforma 123', 'Ciudad de México', '06600', 'MX', true),
    ('addr-2', 'cust-2', 'Insurgentes Sur 456', 'Ciudad de México', '03100', 'MX', true);
