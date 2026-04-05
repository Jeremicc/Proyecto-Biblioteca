SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
SET AUTOCOMMIT = 0;
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;


CREATE DATABASE bibliotecaProj;
USE bibliotecaProj;

CREATE TABLE `libros` (
  `id` int(11) NOT NULL,
  `title` varchar(255) NOT NULL,
  `date` varchar(255) NOT NULL,
  `author` varchar(255) NOT NULL,
  `category` varchar(255) NOT NULL,
  `edit` varchar(255) NOT NULL,
  `lang` varchar(255) NOT NULL,
  `pages` varchar(255) NOT NULL,
  `description` varchar(255) NOT NULL,
  `ejemplares` varchar(255) NOT NULL,
  `stock` int(11) NOT NULL,
  `available` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `lendings`
--

CREATE TABLE `prestamos` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `book_id` int(11) NOT NULL,
  `date_out` varchar(255) NOT NULL,
  `date_return` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `users`
--

CREATE TABLE `usuario` (
  `id` int(11) NOT NULL,
  `name` varchar(30) NOT NULL,
  `last_name_p` varchar(30) NOT NULL,
  `last_name_m` varchar(30) NOT NULL,
  `domicilio` varchar(250) DEFAULT NULL,
  `tel` varchar(25) DEFAULT NULL,
  `sanctions` int(11) DEFAULT '0',
  `sanc_money` int(11) NOT NULL DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- Cargar Lib
INSERT INTO `libros` (`id`, `title`, `date`, `author`, `category`, `edit`, `lang`, `pages`, `description`, `ejemplares`, `stock`, `available`) VALUES
(1, 'Matemáticas para Primaria', '2015', 'Carlos Rodríguez', 'Educativo', 'Ediciones ABC', 'Español', '300', 'Libro de texto para niños de primaria con ejercicios y ejemplos', '20', 20, 2),
(2, 'Historia Universal', '2018', 'Ana González', 'Educativo', 'Editorial XYZ', 'Español', '450', 'Una visión completa de los eventos históricos mundiales', '15', 15, 15),
(3, 'Ciencias Naturales 5to', '2020', 'Pedro Fernández', 'Educativo', 'Ediciones del Saber', 'Español', '350', 'Libro de ciencias para nivel 5 de primaria', '25', 25, 25),
(4, 'Literatura Clásica para Jóvenes', '2017', 'Laura Martínez', 'Literatura', 'Editorial Lumen', 'Español', '500', 'Compilación de obras clásicas adaptadas para jóvenes', '10', 10, 10),
(5, 'Geografía del Mundo', '2019', 'Ricardo Pérez', 'Educativo', 'Ediciones Atlántico', 'Español', '280', 'Estudio de la geografía de los continentes y países', '30', 30, 30),
(6, 'Física y Química para Secundaria', '2021', 'Miguel Soto', 'Educativo', 'Ediciones de Ciencia', 'Español', '400', 'Curso completo de física y química para nivel secundario', '18', 18, 18),
(7, 'Inglés para Principiantes', '2022', 'Sarah White', 'Educativo', 'Lexicon Books', 'Inglés', '250', 'Manual básico para aprender inglés', '22', 22, 22),
(8, 'Biología Humana', '2016', 'Esteban López', 'Ciencias', 'Ediciones Bio', 'Español', '420', 'Estudio sobre el cuerpo humano y su funcionamiento', '12', 12, 12),
(9, 'Introducción a la Filosofía', '2023', 'Elena Castro', 'Filosofía', 'Ediciones Pensar', 'Español', '350', 'Conceptos y temas básicos de la filosofía', '16', 16, 16),
(10, 'Matemáticas Avanzadas', '2022', 'Martín Vega', 'Educativo', 'Ediciones Alfa', 'Español', '400', 'Libro de matemáticas avanzadas para secundaria', '13', 13, 13),
(11, 'Arte y Creatividad', '2018', 'Verónica Ruiz', 'Arte', 'Editorial Creativa', 'Español', '270', 'Guía para desarrollar habilidades artísticas en jóvenes', '19', 19, 19),
(12, 'Programación para Niños', '2021', 'Luis Morales', 'Tecnología', 'Ediciones Digital', 'Español', '320', 'Introducción a la programación con ejemplos para niños', '10', 10, 10),
(13, 'El Universo y sus Misterios', '2020', 'Alberto Castro', 'Ciencias', 'Ediciones Galácticas', 'Español', '480', 'Exploración del universo y sus elementos', '17', 17, 17),
(14, 'Psicología Básica', '2019', 'Julián Medina', 'Psicología', 'Editorial Mind', 'Español', '330', 'Introducción a los conceptos de psicología', '14', 14, 14),
(15, 'El Mundo de los Dinosaurios', '2022', 'Martina Torres', 'Ciencias', 'Ediciones Prehistoria', 'Español', '250', 'Libro de divulgación sobre los dinosaurios para jóvenes', '20', 20, 20);


-- Cargar Us
INSERT INTO `usuario` (`id`, `name`, `last_name_p`, `last_name_m`, `domicilio`, `tel`, `sanctions`, `sanc_money`) VALUES
(1, 'Juan', 'Pérez', 'González', 'Calle Falsa 123', '947346289', 0, 0),
(2, 'Ana', 'López', 'Ramírez', 'Avenida Siempre Viva 456', '932429381', 0, 0),
(3, 'Jeremicc', 'Salirrosas', 'Maza', 'Calle del Sol 789', '955774167', 0, 0),
(4, 'Laura', 'García', 'Alvarez', 'Calle Nueva 10', '984765632', 0, 0),
(5, 'Carlos', 'Rodríguez', 'Sánchez', 'Calle Pez 22', '947364536', 0, 0),
(6, 'Isabel', 'Fernández', 'Torres', 'Calle Real 5', '948273664', 0, 0),
(7, 'Miguel', 'Vega', 'Castro', 'Calle Gran 88', '955733984', 0, 0),
(8, 'Sara', 'Molina', 'Gómez', 'Calle Verde 45', '951273645', 0, 0),
(9, 'José', 'Jiménez', 'Martín', 'Calle de la Luna 9', '923746354', 0, 0),
(10, 'Ricardo', 'Pérez', 'López', 'Calle del Sol 300', '947625343', 0, 0),
(11, 'Verónica', 'Ruiz', 'Castro', 'Calle Alta 34', '943748394', 0, 0),
(12, 'Esteban', 'Gómez', 'Hidalgo', 'Calle Baja 7', '927466353', 0, 0),
(13, 'María', 'Cruz', 'Bravo', 'Calle Progreso 11', '993273654', 0, 0),
(14, 'Luis', 'Morales', 'Flores', 'Calle del Río 52', '555-7788', 0, 0),
(15, 'Elena', 'Castro', 'Pérez', 'Calle del Bosque 14', '555-8899', 0, 0);





























-- Índices para tablas volcadas
--

--
-- Indices de la tabla `books`
--
ALTER TABLE `libros`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `lendings`
--
ALTER TABLE `prestamos`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `users`
--
ALTER TABLE `usuario`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `books`
--
ALTER TABLE `libros`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `lendings`
--
ALTER TABLE `prestamos`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `users`
--
ALTER TABLE `usuario`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;