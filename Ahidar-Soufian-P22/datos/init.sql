-- P22 - Estados de una entidad
-- Crea la base de datos ad_p22, la tabla tareas y carga 30 tareas de estudio.
-- Se puede ejecutar tantas veces como haga falta: deja los datos como al principio.

SET NAMES utf8mb4;

CREATE DATABASE IF NOT EXISTS ad_p22 CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE ad_p22;

DROP TABLE IF EXISTS tareas;

CREATE TABLE tareas (
    id              BIGINT       NOT NULL AUTO_INCREMENT,
    titulo          VARCHAR(100) NOT NULL,
    asignatura      VARCHAR(40)  NOT NULL,
    fecha_entrega   DATE         NOT NULL,
    horas_estimadas INT          NOT NULL,
    completada      BOOLEAN      NOT NULL DEFAULT FALSE,
    PRIMARY KEY (id)
);

INSERT INTO tareas (titulo, asignatura, fecha_entrega, horas_estimadas, completada) VALUES
('Ejercicios de derivadas', 'Matemáticas', '2027-01-12', 3, TRUE),
('Redacción sobre mi barrio', 'Lengua', '2027-01-14', 2, FALSE),
('Práctica de consultas SQL', 'Bases de datos', '2027-01-18', 4, FALSE),
('Vocabulario de la unidad 5', 'Inglés', '2027-01-19', 1, FALSE),
('Esquema de la Revolución Industrial', 'Historia', '2027-01-20', 2, FALSE),
('Problemas de cinemática', 'Física', '2027-01-21', 3, FALSE),
('Formulación inorgánica', 'Química', '2027-01-22', 2, FALSE),
('Juego del ahorcado en Java', 'Programación', '2027-01-25', 2, FALSE),
('Mapa conceptual de la célula', 'Biología', '2027-01-26', 2, FALSE),
('Listening de la unidad 6', 'Inglés', '2027-01-27', 1, TRUE),
('Comentario de un poema', 'Lengua', '2027-01-28', 3, FALSE),
('Diagrama entidad-relación de una tienda', 'Bases de datos', '2027-01-29', 3, FALSE),
('Integrales inmediatas', 'Matemáticas', '2027-02-01', 4, FALSE),
('Presentación sobre energías renovables', 'Física', '2027-02-02', 5, FALSE),
('Línea del tiempo del siglo XX', 'Historia', '2027-02-03', 2, FALSE),
('Ajuste de reacciones químicas', 'Química', '2027-02-04', 2, TRUE),
('Clases y objetos: ejercicios', 'Programación', '2027-02-05', 3, FALSE),
('Writing: un correo a una amiga', 'Inglés', '2027-02-08', 1, FALSE),
('Lectura del capítulo 3', 'Lengua', '2027-02-09', 2, TRUE),
('Normalización hasta la 3FN', 'Bases de datos', '2027-02-10', 3, FALSE),
('Matrices y determinantes', 'Matemáticas', '2027-02-11', 4, FALSE),
('Informe del laboratorio de óptica', 'Física', '2027-02-12', 3, FALSE),
('Resumen de la Guerra Fría', 'Historia', '2027-02-15', 2, FALSE),
('Fichas de la tabla periódica', 'Química', '2027-02-16', 1, TRUE),
('Ficheros de texto en Java', 'Programación', '2027-02-17', 3, FALSE),
('Exposición oral sobre un libro', 'Lengua', '2027-02-18', 2, FALSE),
('Phrasal verbs más comunes', 'Inglés', '2027-02-19', 1, FALSE),
('Problemas de probabilidad', 'Matemáticas', '2027-02-22', 3, FALSE),
('Ecosistemas de la Comunidad de Madrid', 'Biología', '2027-02-23', 2, FALSE),
('Proyecto final de programación', 'Programación', '2027-03-01', 8, FALSE);
