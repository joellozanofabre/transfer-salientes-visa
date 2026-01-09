-- ============================================
-- ESQUEMA DE BASE DE DATOS - TABLAS
-- ============================================

-- Tabla de transacciones
CREATE TABLE IF NOT EXISTS transactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    transaction_id VARCHAR(50) NOT NULL UNIQUE,
    amount DECIMAL(15,2) NOT NULL,
    currency VARCHAR(3) NOT NULL,
    account_number VARCHAR(50) NOT NULL,
    account_type VARCHAR(20) NOT NULL,
    transaction_date TIMESTAMP NOT NULL,
    status VARCHAR(20) NOT NULL,
    merchant_name VARCHAR(100),
    merchant_country VARCHAR(3),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ============================================
-- DATOS DE PRUEBA
-- ============================================

-- Limpiar datos existentes (opcional)
DELETE FROM transactions;

-- Insertar datos de prueba (usando sintaxis H2 válida)
INSERT INTO transactions (transaction_id, amount, currency, account_number, account_type, transaction_date, status, merchant_name, merchant_country) 
VALUES 
('TXN001', 1500.75, 'USD', 'ACC1234567890', 'SAVINGS', DATEADD('DAY', -1, CURRENT_TIMESTAMP), 'PENDING', 'Amazon', 'US'),
('TXN002', 250.50, 'USD', 'ACC0987654321', 'CHECKING', DATEADD('HOUR', -12, CURRENT_TIMESTAMP), 'PENDING', 'Walmart', 'US'),
('TXN003', 75.25, 'USD', 'ACC1122334455', 'SAVINGS', DATEADD('HOUR', -6, CURRENT_TIMESTAMP), 'PENDING', 'Starbucks', 'US'),
('TXN004', 1200.00, 'USD', 'ACC5566778899', 'CHECKING', DATEADD('HOUR', -3, CURRENT_TIMESTAMP), 'PENDING', 'Apple', 'US'),
('TXN005', 50.00, 'USD', 'ACC9988776655', 'SAVINGS', DATEADD('HOUR', -1, CURRENT_TIMESTAMP), 'PENDING', 'Netflix', 'US');