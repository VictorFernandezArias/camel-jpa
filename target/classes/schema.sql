-- Este script crea las tablas necesarias al iniciar la aplicación.

-- Eliminar tablas si ya existen para un inicio limpio
DROP TABLE IF EXISTS payment_analysis;
DROP TABLE IF EXISTS payments;

-- Tabla para almacenar los pagos entrantes
CREATE TABLE payments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    currency VARCHAR(3) NOT NULL
);

-- Tabla para almacenar el resultado del análisis de fraude
CREATE TABLE payment_analysis (
    analysis_id INT AUTO_INCREMENT PRIMARY KEY,
    payment_id INT NOT NULL,
    fraud_score DECIMAL(5, 2),
    analysis_status VARCHAR(20) DEFAULT 'Pending',
    FOREIGN KEY (payment_id) REFERENCES payments(id)
);
