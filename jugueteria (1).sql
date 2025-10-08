-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 04-06-2025 a las 06:28:28
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `jugueteria`
--

DELIMITER $$
--
-- Procedimientos
--
CREATE DEFINER=`root`@`localhost` PROCEDURE `ActualizarStock` (IN `p_ID_Producto` INT, IN `p_Cantidad` INT)   BEGIN
    UPDATE Productos
    SET Stock = Stock - p_Cantidad
    WHERE ID_Producto = p_ID_Producto;
END$$

DELIMITER ;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `clientes`
--

CREATE TABLE `clientes` (
  `ID_Cliente` varchar(10) DEFAULT NULL,
  `Nombre` varchar(20) DEFAULT NULL,
  `apellido` varchar(20) DEFAULT NULL,
  `correo` varchar(20) DEFAULT NULL,
  `telefono` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `clientes`
--

INSERT INTO `clientes` (`ID_Cliente`, `Nombre`, `apellido`, `correo`, `telefono`) VALUES
('01', 'Ernesto', 'Rivera', 'Ernesto@gmail.com', '3301020304'),
('02', 'Emiliano', 'Lopez', 'Emiliano@gmail.com', '330020305'),
('03', 'Allisson', 'Reyes', 'Allisson@gmail.com', '330020306'),
('04', 'Juan', 'Perez', 'Juan@gmail.com', '330020307'),
('05', 'Pedro', 'Juarez', 'Pedro@gmail.com', '330020308');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `detalle_ventas`
--

CREATE TABLE `detalle_ventas` (
  `ID_Detalle` int(11) NOT NULL,
  `ID_Venta` int(11) DEFAULT NULL,
  `ID_Producto` int(11) DEFAULT NULL,
  `Cantidad` int(11) DEFAULT NULL,
  `Subtotal` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `detalle_ventas`
--

INSERT INTO `detalle_ventas` (`ID_Detalle`, `ID_Venta`, `ID_Producto`, `Cantidad`, `Subtotal`) VALUES
(1, 1, 2, 3, '450.00'),
(2, 2, 3, 2, '300.00'),
(3, 3, 1, 1, '150.00'),
(4, 4, 5, 4, '600.00'),
(5, 5, 4, 2, '320.00');

--
-- Disparadores `detalle_ventas`
--
DELIMITER $$
CREATE TRIGGER `ReducirStock` AFTER INSERT ON `detalle_ventas` FOR EACH ROW BEGIN
    UPDATE Productos
    SET Stock = Stock - NEW.Cantidad
    WHERE ID_Producto = NEW.ID_Producto;
END
$$
DELIMITER ;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `productos`
--

CREATE TABLE `productos` (
  `ID_Producto` varchar(10) DEFAULT NULL,
  `Nombre` varchar(20) DEFAULT NULL,
  `categoria` varchar(20) DEFAULT NULL,
  `precio` varchar(20) DEFAULT NULL,
  `stock` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `productos`
--

INSERT INTO `productos` (`ID_Producto`, `Nombre`, `categoria`, `precio`, `stock`) VALUES
('1', 'Carro a control', 'Electrónicos', '450.0', '25'),
('2', 'Peluche oso', 'Peluches', '120.0', '40'),
('3', 'Rompecabezas 500p', 'Educativos', '200.0', '30'),
('4', 'Barbie', 'Juguete', '350.0', '15'),
('5', 'Drone', 'Electrónicos', '850.0', '10'),
('6', 'Peluche Dinosaurio', 'Peluches', '180.0', '20'),
('7', 'Memorama', 'Educativos', '220.0', '35'),
('8', 'Tren de madera', 'Juguete', '400.0', '12'),
('9', 'Robot', 'Electrónicos', '900.0', '8'),
('10', 'Peluche unicornio', 'Peluches', '160.0', '22');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `ventas`
--

CREATE TABLE `ventas` (
  `ID_Venta` varchar(10) DEFAULT NULL,
  `ID_Cliente` varchar(20) DEFAULT NULL,
  `ID_Producto` varchar(20) DEFAULT NULL,
  `cantidad` varchar(20) DEFAULT NULL,
  `Fecha_Venta` varchar(20) DEFAULT NULL,
  `Total` decimal(10,2) NOT NULL DEFAULT 0.00
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `ventas`
--

INSERT INTO `ventas` (`ID_Venta`, `ID_Cliente`, `ID_Producto`, `cantidad`, `Fecha_Venta`, `Total`) VALUES
('01', '01', '01', '25', '19Feb2025', 450.00),
('02', '02', '02', '33', '15Feb2025', 300.00),
('03', '03', '03', '20', '17Feb2025', 150.00),
('04', '04', '04', '40', '20Feb2025', 600.00),
('05', '05', '05', '30', '22Feb2025', 320.00);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `detalle_ventas`
--
ALTER TABLE `detalle_ventas`
  ADD PRIMARY KEY (`ID_Detalle`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `detalle_ventas`
--
ALTER TABLE `detalle_ventas`
  MODIFY `ID_Detalle` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

DELIMITER $$
--
-- Eventos
--
CREATE DEFINER=`root`@`localhost` EVENT `RevisarStockBajo` ON SCHEDULE EVERY 1 DAY STARTS '2025-03-02 08:00:00' ON COMPLETION NOT PRESERVE ENABLE DO BEGIN
    INSERT INTO Alertas_Stock (ID_Producto, Stock_Actual, Fecha_Alerta)
    SELECT ID_Producto, Stock, NOW()
    FROM Productos
    WHERE Stock < 5;
END$$

DELIMITER ;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
