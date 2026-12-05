CREATE DATABASE IF NOT EXISTS smart_support_db;
USE smart_support_db;

CREATE TABLE IF NOT EXISTS tickets (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cliente_nombre VARCHAR(100) NOT NULL,
    cliente_email VARCHAR(100) NOT NULL,
    asunto VARCHAR(150) NOT NULL,
    descripcion TEXT NOT NULL,
    prioridad ENUM('CRITICA', 'ALTA', 'MEDIA') NOT NULL,
    estado ENUM('ABIERTO', 'EN_PROCESO', 'RESUELTO') DEFAULT 'ABIERTO',
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Datos iniciales de prueba
INSERT INTO tickets (cliente_nombre, cliente_email, asunto, descripcion, prioridad, estado)
VALUES 
('Empresa Caribe SAS', 'soporte@caribesas.co', 'Caida del servidor principal', 'El sistema de facturacion no responde desde las 8am', 'CRITICA', 'ABIERTO'),
('Tienda Cartagena', 'ventas@tiendactg.com', 'Consulta de factura', 'Necesito descargar el comprobante del mes pasado', 'ALTA', 'EN_PROCESO');
