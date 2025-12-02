-- Script de creación de base de datos para Sistema de Gestión de Biblioteca
-- MySQL 8.0+

CREATE DATABASE IF NOT EXISTS biblioteca_db;
USE biblioteca_db;

-- Tabla de Usuarios
CREATE TABLE IF NOT EXISTS usuarios (
    codigo INT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    tipo_usuario ENUM('ESTUDIANTE', 'PROFESOR', 'ADMINISTRADOR') NOT NULL,
    estado ENUM('ACTIVO', 'INACTIVO') DEFAULT 'ACTIVO',
    password VARCHAR(255),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla de Libros
CREATE TABLE IF NOT EXISTS libros (
    codigo INT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(200) NOT NULL,
    isbn VARCHAR(20) UNIQUE,
    cantidad_disponible INT DEFAULT 0,
    cantidad_total INT DEFAULT 0,
    categoria VARCHAR(100),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla de Préstamos
CREATE TABLE IF NOT EXISTS prestamos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo_usuario INT NOT NULL,
    codigo_libro INT NOT NULL,
    fecha_prestamo TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_devolucion TIMESTAMP NULL,
    fecha_devolucion_esperada DATE NOT NULL,
    estado ENUM('ACTIVO', 'DEVUELTO', 'VENCIDO') DEFAULT 'ACTIVO',
    multa DECIMAL(10,2) DEFAULT 0.00,
    FOREIGN KEY (codigo_usuario) REFERENCES usuarios(codigo) ON DELETE CASCADE,
    FOREIGN KEY (codigo_libro) REFERENCES libros(codigo) ON DELETE CASCADE,
    INDEX idx_usuario (codigo_usuario),
    INDEX idx_libro (codigo_libro),
    INDEX idx_estado (estado)
);

-- Tabla de Reservas
CREATE TABLE IF NOT EXISTS reservas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo_usuario INT NOT NULL,
    codigo_libro INT NOT NULL,
    fecha_reserva TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_vencimiento DATE NOT NULL,
    estado ENUM('PENDIENTE', 'COMPLETADA', 'CANCELADA') DEFAULT 'PENDIENTE',
    FOREIGN KEY (codigo_usuario) REFERENCES usuarios(codigo) ON DELETE CASCADE,
    FOREIGN KEY (codigo_libro) REFERENCES libros(codigo) ON DELETE CASCADE,
    INDEX idx_usuario (codigo_usuario),
    INDEX idx_libro (codigo_libro),
    INDEX idx_estado (estado)
);

-- Datos de ejemplo
INSERT INTO usuarios (codigo, nombre, apellido, email, tipo_usuario, estado, password) VALUES
(20210001, 'Juan', 'Pérez Gómez', 'juan.perez@universidad.edu', 'ESTUDIANTE', 'ACTIVO', 'password123'),
(20210002, 'María', 'López Ruiz', 'maria.lopez@universidad.edu', 'ESTUDIANTE', 'ACTIVO', 'password123'),
(20210003, 'Carlos', 'García Torres', 'carlos.garcia@universidad.edu', 'PROFESOR', 'ACTIVO', 'password123'),
(20210004, 'Ana', 'Martínez Silva', 'ana.martinez@universidad.edu', 'ADMINISTRADOR', 'ACTIVO', 'admin123');

INSERT INTO libros (codigo, titulo, autor, isbn, cantidad_disponible, cantidad_total, categoria) VALUES
(1001, 'Introducción a la Programación', 'Thomas Cormen', '978-0123456789', 5, 10, 'Informática'),
(1002, 'Cálculo Diferencial', 'James Stewart', '978-0123456790', 3, 8, 'Matemáticas'),
(1003, 'Física Universitaria', 'Sears & Zemansky', '978-0123456791', 4, 7, 'Física'),
(1004, 'Química General', 'Raymond Chang', '978-0123456792', 6, 10, 'Química'),
(1005, 'Estructuras de Datos', 'Robert Lafore', '978-0123456793', 2, 5, 'Informática'),
(1006, 'Álgebra Lineal', 'David Lay', '978-0123456794', 4, 6, 'Matemáticas');

