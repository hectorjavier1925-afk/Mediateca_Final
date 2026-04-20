-- ============================================
-- BASE DE DATOS: SISTEMA MEDIATECA
-- ============================================

CREATE DATABASE IF NOT EXISTS mediateca;
USE mediateca;

-- Tabla base: Material
CREATE TABLE IF NOT EXISTS Material (
    codigo VARCHAR(10) PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    unidades INT NOT NULL DEFAULT 1,
    tipo VARCHAR(20) NOT NULL  -- 'LIBRO', 'REVISTA', 'CDAUDIO', 'DVD'
);

-- Tabla: Material Escrito
CREATE TABLE IF NOT EXISTS MaterialEscrito (
    codigo VARCHAR(10) PRIMARY KEY,
    editorial VARCHAR(100),
    FOREIGN KEY (codigo) REFERENCES Material(codigo) ON DELETE CASCADE
);

-- Tabla: Material Audiovisual
CREATE TABLE IF NOT EXISTS MaterialAudiovisual (
    codigo VARCHAR(10) PRIMARY KEY,
    duracion INT,       -- en minutos
    genero VARCHAR(50),
    FOREIGN KEY (codigo) REFERENCES Material(codigo) ON DELETE CASCADE
);

-- Tabla: Libro
CREATE TABLE IF NOT EXISTS Libro (
    codigo VARCHAR(10) PRIMARY KEY,
    ISBN VARCHAR(20),
    autor VARCHAR(100),
    num_paginas INT,
    anio_publicacion INT,
    FOREIGN KEY (codigo) REFERENCES MaterialEscrito(codigo) ON DELETE CASCADE
);

-- Tabla: Revista
CREATE TABLE IF NOT EXISTS Revista (
    codigo VARCHAR(10) PRIMARY KEY,
    periodicidad VARCHAR(50),
    fecha_publicacion DATE,
    FOREIGN KEY (codigo) REFERENCES MaterialEscrito(codigo) ON DELETE CASCADE
);

-- Tabla: CDAudio
CREATE TABLE IF NOT EXISTS CDAudio (
    codigo VARCHAR(10) PRIMARY KEY,
    artista VARCHAR(100),
    num_canciones INT,
    FOREIGN KEY (codigo) REFERENCES MaterialAudiovisual(codigo) ON DELETE CASCADE
);

-- Tabla: DVD
CREATE TABLE IF NOT EXISTS DVD (
    codigo VARCHAR(10) PRIMARY KEY,
    director VARCHAR(100),
    FOREIGN KEY (codigo) REFERENCES MaterialAudiovisual(codigo) ON DELETE CASCADE
);

-- Datos de prueba
INSERT INTO Material VALUES ('L001','Cien Años de Soledad',3,'LIBRO');
INSERT INTO MaterialEscrito VALUES ('L001','Editorial Sudamericana');
INSERT INTO Libro VALUES ('L001','978-84-376-0494-7','Gabriel García Márquez',432,1967);

INSERT INTO Material VALUES ('R001','National Geographic',5,'REVISTA');
INSERT INTO MaterialEscrito VALUES ('R001','National Geographic Society');
INSERT INTO Revista VALUES ('R001','Mensual','2024-01-01');

INSERT INTO Material VALUES ('CD001','Thriller',2,'CDAUDIO');
INSERT INTO MaterialAudiovisual VALUES ('CD001',42,'Pop');
INSERT INTO CDAudio VALUES ('CD001','Michael Jackson',9);

INSERT INTO Material VALUES ('D001','El Padrino',4,'DVD');
INSERT INTO MaterialAudiovisual VALUES ('D001',175,'Drama');
INSERT INTO DVD VALUES ('D001','Francis Ford Coppola');
