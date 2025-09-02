-- Este script inserta datos de prueba al iniciar la aplicación.

-- Insertar algunos pagos
INSERT INTO payments (user_id, amount, currency) VALUES (101, 45.50, 'USD');
INSERT INTO payments (user_id, amount, currency) VALUES (102, 15000.00, 'EUR'); -- Sospechoso
INSERT INTO payments (user_id, amount, currency) VALUES (103, 120.00, 'USD');
INSERT INTO payments (user_id, amount, currency) VALUES (101, 88.20, 'EUR');
INSERT INTO payments (user_id, amount, currency) VALUES (104, 25000.00, 'USD'); -- Sospechoso

-- Crear registros correspondientes en la tabla de análisis
INSERT INTO payment_analysis (payment_id) SELECT id FROM payments;
