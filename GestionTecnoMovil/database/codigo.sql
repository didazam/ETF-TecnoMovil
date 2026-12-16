CREATE DATABASE IF NOT EXISTS tecnomovil_et

CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

use tecnomovil_et;

DROP TABLE IF EXISTS dispositivo;

CREATE TABLE dispositivo(
    codigo varchar(7) not null,
    tipo VARCHAR(15) NOT NULL,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    pulgada_pantalla DOUBLE NOT NULL,
    capacidad_bateria INT NOT NULL,
    almacenamiento INT NOT NULL,
    memoria_ram INT NOT NULL,
    estado_dispositivo VARCHAR(20) NOT NULL,
    incluye_lapiz BOOLEAN NULL,
    tipo_pantalla VARCHAR(10) NULL,
    tipo_certificacion VARCHAR(25) NULL,
    cant_mpx INT NULL,
    tipo_uso VARCHAR(15) NULL,
    teclado_ilum BOOLEAN NULL,
    CONSTRAINT pk_dispositivo PRIMARY KEY (codigo)
);
CREATE TABLE sucursal(
    codigo varchar(6) NOT NULL,
    nombre varchar(60) NOT NULL,
    ciudad VARCHAR(40) NOT NULL,
    telefono INT(9) NOT NULL
    CONSTRAINT pk_sucursal PRIMARY KEY (codigo)
);
INSERT INTO dispositivo (codigo, tipo, marca, modelo, pulgada_pantalla, capacidad_bateria, almacenamiento, memoria_ram, estado_dispositivo, incluye_lapiz, tipo_pantalla, tipo_certificacion, cant_mpx, tipo_uso, teclado_ilum)
VALUES ('TB-2043','Tablet','Samsung','Galaxy Tab S10',11,8000,128,8,'En bodega',TRUE,'Oled',NULL,NULL,NULL,NULL),
       ('TL-2015', 'Telefono', 'Motorola', 'Edge 50',       6.7,  4500,  256, 12, 'En vitrina', NULL,  NULL,   'IP68', 50,   NULL,        NULL),
       ('NB-1450', 'Notebook', 'Asus',     'ROG Strix 16', 16.0,  12000, 1024, 32, 'Reservado',  NULL,  NULL,   NULL,   NULL, 'Gamer',     TRUE);
INSERT INTO sucursal(codigo, nombre, ciudad, telefono)
VALUES ('SUC-01','Ruch Ventas','Concepcion',932567544)