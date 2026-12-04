CREATE DATABASE IF NOT EXISTS novaplay;
USE novaplay;

CREATE TABLE cliente(
rut VARCHAR(12) PRIMARY KEY,
nombre_completo VARCHAR(80) NOT NULL,
telefono VARCHAR(9) NOT NULL
);

CREATE TABLE producto(
codigo VARCHAR(10) PRIMARY KEY,
tipo VARCHAR(20) NOT NULL,
nombre VARCHAR(60) NOT NULL,
marca VARCHAR(40) NOT NULL,
precio_base INT NOT NULL,
estado VARCHAR(20) NOT NULL,
plataforma VARCHAR(20),
edicion VARCHAR(20),
almacenamiento_gb INT,
conexion VARCHAR(20),
meses_garantia INT,
rut_cliente VARCHAR(12) NOT NULL,
FOREIGN KEY (rut_cliente) REFERENCES cliente(rut)
);