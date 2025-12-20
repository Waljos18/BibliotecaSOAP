-- Script SQL para crear la base de datos y tablas del Sistema de Gestión de Biblioteca

-- Crear base de datos
CREATE DATABASE IF NOT EXISTS biblioteca_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE biblioteca_db;

-- Tabla de usuarios
CREATE TABLE IF NOT EXISTS usuarios (
    id_usuario BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero_identificacion VARCHAR(50) UNIQUE NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    telefono VARCHAR(20),
    tipo_usuario VARCHAR(20) NOT NULL DEFAULT 'ESTUDIANTE',
    estado VARCHAR(20) NOT NULL DEFAULT 'ACTIVO',
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    INDEX idx_email (email),
    INDEX idx_username (username),
    INDEX idx_numero_identificacion (numero_identificacion)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla de libros
CREATE TABLE IF NOT EXISTS libros (
    id_libro BIGINT AUTO_INCREMENT PRIMARY KEY,
    isbn VARCHAR(20) UNIQUE NOT NULL,
    titulo VARCHAR(200) NOT NULL,
    autor VARCHAR(200) NOT NULL,
    editorial VARCHAR(100),
    anio_publicacion INT,
    categoria VARCHAR(50),
    ejemplares_disponibles INT NOT NULL DEFAULT 0,
    ejemplares_totales INT NOT NULL DEFAULT 0,
    descripcion TEXT,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    estado VARCHAR(20) NOT NULL DEFAULT 'DISPONIBLE',
    INDEX idx_isbn (isbn),
    INDEX idx_titulo (titulo),
    INDEX idx_autor (autor),
    INDEX idx_categoria (categoria)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla de préstamos
CREATE TABLE IF NOT EXISTS prestamos (
    id_prestamo BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_usuario BIGINT NOT NULL,
    id_libro BIGINT NOT NULL,
    fecha_prestamo TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_devolucion_esperada DATE NOT NULL,
    fecha_devolucion_real TIMESTAMP NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'ACTIVO',
    observaciones TEXT,
    multa DECIMAL(10,2) DEFAULT 0.0,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE,
    FOREIGN KEY (id_libro) REFERENCES libros(id_libro) ON DELETE CASCADE,
    INDEX idx_usuario (id_usuario),
    INDEX idx_libro (id_libro),
    INDEX idx_fecha_devolucion (fecha_devolucion_esperada),
    INDEX idx_estado (estado)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla de reservas
CREATE TABLE IF NOT EXISTS reservas (
    id_reserva BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_usuario BIGINT NOT NULL,
    id_libro BIGINT NOT NULL,
    fecha_reserva TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_limite DATE NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'PENDIENTE',
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE,
    FOREIGN KEY (id_libro) REFERENCES libros(id_libro) ON DELETE CASCADE,
    INDEX idx_usuario (id_usuario),
    INDEX idx_libro (id_libro),
    INDEX idx_estado (estado)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Datos de ejemplo
INSERT INTO usuarios (numero_identificacion, nombre, email, telefono, tipo_usuario, estado, username, password) VALUES
('1234567890', 'Juan Pérez', 'juan.perez@universidad.edu', '3001234567', 'ESTUDIANTE', 'ACTIVO', 'jperez', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'), -- password: password123
('0987654321', 'María García', 'maria.garcia@universidad.edu', '3007654321', 'PROFESOR', 'ACTIVO', 'mgarcia', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'), -- password: password123
('1122334455', 'Carlos Rodríguez', 'carlos.rodriguez@universidad.edu', '3001122334', 'ADMINISTRATIVO', 'ACTIVO', 'crodriguez', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'); -- password: password123

INSERT INTO libros (isbn, titulo, autor, editorial, anio_publicacion, categoria, ejemplares_disponibles, ejemplares_totales, descripcion, estado) VALUES
('978-0-123456-78-9', 'Introducción a la Programación', 'John Smith', 'Editorial Técnica', 2020, 'Tecnología', 5, 10, 'Libro introductorio sobre programación', 'DISPONIBLE'),
('978-0-987654-32-1', 'Base de Datos Avanzadas', 'Jane Doe', 'Editorial Informática', 2021, 'Tecnología', 3, 5, 'Guía completa sobre bases de datos', 'DISPONIBLE'),
('978-0-555555-55-5', 'Historia del Arte Moderno', 'Roberto Martínez', 'Editorial Cultural', 2019, 'Arte', 2, 3, 'Análisis del arte moderno', 'DISPONIBLE'),
('978-0-444444-44-4', 'Matemáticas Aplicadas', 'Ana López', 'Editorial Científica', 2022, 'Matemáticas', 8, 10, 'Matemáticas para ingeniería', 'DISPONIBLE');

