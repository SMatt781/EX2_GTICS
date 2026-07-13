CREATE DATABASE gameshop4;
USE gameshop4;

CREATE TABLE generos (
    idgenero INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL
);

CREATE TABLE plataformas (
    idplataforma INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL
);

CREATE TABLE editoras (
    ideditora INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL
);

CREATE TABLE distribuidoras (
    iddistribuidora INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL
);

CREATE TABLE juegos (
    idjuego INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    idgenero INT NOT NULL,
    idplataforma INT NOT NULL,
    ideditora INT NOT NULL,
    iddistribuidora INT NOT NULL,

    FOREIGN KEY (idgenero)
        REFERENCES generos(idgenero),

    FOREIGN KEY (idplataforma)
        REFERENCES plataformas(idplataforma),

    FOREIGN KEY (ideditora)
        REFERENCES editoras(ideditora),

    FOREIGN KEY (iddistribuidora)
        REFERENCES distribuidoras(iddistribuidora)
);

INSERT INTO generos(nombre)
VALUES ('Aventura');

INSERT INTO plataformas(nombre)
VALUES ('PC');

INSERT INTO editoras(nombre)
VALUES ('Mojang');

INSERT INTO distribuidoras(nombre)
VALUES ('Microsoft');

INSERT INTO juegos(
    nombre,
    precio,
    idgenero,
    idplataforma,
    ideditora,
    iddistribuidora
)
VALUES (
    'Minecraft',
    99.90,
    1,
    1,
    1,
    1
);