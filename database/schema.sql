-- ============================================
-- Base de datos: sistema_certificados
-- ============================================

CREATE DATABASE IF NOT EXISTS sistema_certificados
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE sistema_certificados;

-- ============================================
-- Tabla: certificados
-- ============================================
CREATE TABLE IF NOT EXISTS certificados (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    -- Código único generado automáticamente
    codigo VARCHAR(20) NOT NULL UNIQUE,

    -- Datos de la institución
    institucion_nombre VARCHAR(255) NOT NULL,
    institucion_partida VARCHAR(100),
    institucion_direccion VARCHAR(255),
    institucion_telefono VARCHAR(50),
    institucion_correo VARCHAR(150),
    institucion_logo_url VARCHAR(500),

    -- Datos del ciudadano
    nombre_completo VARCHAR(255) NOT NULL,
    dni VARCHAR(20) NOT NULL,

    -- Datos del terreno
    sector VARCHAR(150),
    manzana VARCHAR(50),
    lote VARCHAR(50),
    area VARCHAR(100),

    -- Linderos
    lindero_norte VARCHAR(255),
    lindero_sur VARCHAR(255),
    lindero_este VARCHAR(255),
    lindero_oeste VARCHAR(255),

    -- Observaciones / texto adicional
    observaciones TEXT,

    -- Lugar y fecha
    lugar VARCHAR(150),
    fecha_certificado DATE,

    -- Firmantes
    presidente_nombre VARCHAR(200),
    secretario_nombre VARCHAR(200),
    tesorero_nombre VARCHAR(200),
    firmas_entidades VARCHAR(120),

    -- Marca de agua
    marca_agua BOOLEAN DEFAULT FALSE,

    -- QR
    qr_url VARCHAR(500),

    -- Fechas de auditoría
    fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP

) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
