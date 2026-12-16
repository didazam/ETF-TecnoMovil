CREATE DATABASE IF NOT EXISTS tecnomovil_et

CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

use tecnomovil_et;

DROP TABLE IF EXISTS dispositivo;
DROP TABLE IF EXISTS sucursal;
CREATE TABLE sucursal(
    codigo varchar(6) NOT NULL,
    nombre varchar(60) NOT NULL,
    ciudad VARCHAR(40) NOT NULL,
    telefono INT(9) NOT NULL,
    CONSTRAINT pk_sucursal PRIMARY KEY (codigo)
);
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
    codigo_sucursal VARCHAR(6)NOT NULL,
    incluye_lapiz BOOLEAN NULL,
    tipo_pantalla VARCHAR(10) NULL,
    tipo_certificacion VARCHAR(25) NULL,
    cant_mpx INT NULL,
    tipo_uso VARCHAR(15) NULL,
    teclado_ilum BOOLEAN NULL,
    CONSTRAINT pk_dispositivo PRIMARY KEY (codigo)
);

ALTER TABLE dispositivo ADD CONSTRAINT fk_dispositivo_sucursal FOREIGN KEY (codigo_sucursal) REFERENCES sucursal(codigo);
INSERT INTO sucursal(codigo, nombre, ciudad, telefono)
VALUES ('SUC-01','Ruch Ventas','Concepcion',932567544);
INSERT INTO dispositivo (codigo, tipo, marca, modelo, pulgada_pantalla, capacidad_bateria, almacenamiento, memoria_ram, estado_dispositivo,codigo_sucursal, incluye_lapiz, tipo_pantalla, tipo_certificacion, cant_mpx, tipo_uso, teclado_ilum)
VALUES ('TB-2043','Tablet','Samsung','Galaxy Tab S10',11,8000,128,8,'En bodega','SUC-01',TRUE,'Oled',NULL,NULL,NULL,NULL),
       ('TL-2015', 'Telefono', 'Motorola', 'Edge 50',       6.7,  4500,  256, 12, 'En vitrina','SUC-01', NULL,  NULL,   'IP68', 50,   NULL,        NULL),
       ('NB-1450', 'Notebook', 'Asus',     'ROG Strix 16', 16.0,  12000, 1024, 32, 'Reservado','SUC-01',  NULL,  NULL,   NULL,   NULL, 'Gamer',     TRUE);