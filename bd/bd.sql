-- MySQL dump 10.13  Distrib 8.0.45, for Win64 (x86_64)
--
-- Host: localhost    Database: jetro
-- ------------------------------------------------------
-- Server version	8.0.45

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `clientes`
--

DROP TABLE IF EXISTS `clientes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `clientes` (
  `id_cliente` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `correo` varchar(100) DEFAULT NULL,
  `direccion` varchar(200) DEFAULT NULL,
  `fecha_registro` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_cliente`)
) ENGINE=InnoDB AUTO_INCREMENT=26 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `clientes`
--

LOCK TABLES `clientes` WRITE;
/*!40000 ALTER TABLE `clientes` DISABLE KEYS */;
INSERT INTO `clientes` VALUES (1,'Ana García','3001234567','ana@mail.com','Calle 10 #5-20, Cali','2026-05-06 21:02:14'),(2,'Carlos Martínez','3019876543','carlos@mail.com','Carrera 8 #12-45, Cali','2026-05-06 21:02:14'),(3,'Laura Rodríguez','3024567890','laura@mail.com','Avenida 3N #28-10, Cali','2026-05-06 21:02:14'),(4,'Pedro Sánchez','3031234567','pedro@mail.com','Calle 5 #3-80, Cali','2026-05-06 21:02:14'),(5,'María López','3041234568','maria@mail.com','Carrera 15 #9-60, Cali','2026-05-06 21:02:14'),(6,'Juan Torres','3051234569','juan@mail.com','Calle 23 #7-40, Cali','2026-05-06 21:02:14'),(7,'Sofía Ramírez','3061234560','sofia@mail.com','Carrera 1 #44-20, Cali','2026-05-06 21:02:14'),(8,'Andrés Gómez','3071234561','andres@mail.com','Calle 70N #2-15, Cali','2026-05-06 21:02:14'),(9,'Valentina Cruz','3081234562','vale@mail.com','Avenida 6N #30-50, Cali','2026-05-06 21:02:14'),(10,'Felipe Mora','3091234563','felipe@mail.com','Calle 13 #6-90, Cali','2026-05-06 21:02:14'),(11,'jhon','313373678','@jho','mazz','2026-05-06 22:18:24'),(12,'daniel guti','315677756','@guti','manazah','2026-05-06 22:45:59'),(14,'Ana García','3001234567','ana@mail.com','Calle 10 #5-20, Cali','2026-05-07 13:43:19'),(15,'Carlos Martínez','3019876543','carlos@mail.com','Carrera 8 #12-45, Cali','2026-05-07 13:43:19'),(16,'Laura Rodríguez','3024567890','laura@mail.com','Avenida 3N #28-10, Cali','2026-05-07 13:43:19'),(17,'Pedro Sánchez','3031234567','pedro@mail.com','Calle 5 #3-80, Cali','2026-05-07 13:43:19'),(18,'María López','3041234568','maria@mail.com','Carrera 15 #9-60, Cali','2026-05-07 13:43:19'),(19,'Juan Torres','3051234569','juan@mail.com','Calle 23 #7-40, Cali','2026-05-07 13:43:19'),(20,'Sofía Ramírez','3061234560','sofia@mail.com','Carrera 1 #44-20, Cali','2026-05-07 13:43:19'),(21,'Andrés Gómez','3071234561','andres@mail.com','Calle 70N #2-15, Cali','2026-05-07 13:43:19'),(22,'Valentina Cruz','3081234562','vale@mail.com','Avenida 6N #30-50, Cali','2026-05-07 13:43:19'),(25,'jhon deybo','martinez','@55','29','2026-05-11 11:00:33');
/*!40000 ALTER TABLE `clientes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `detalle_pedido`
--

DROP TABLE IF EXISTS `detalle_pedido`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalle_pedido` (
  `id_detalle` int NOT NULL AUTO_INCREMENT,
  `id_pedido` int NOT NULL,
  `id_producto` int NOT NULL,
  `cantidad` int NOT NULL,
  `precio_unitario` decimal(10,2) NOT NULL,
  `subtotal` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id_detalle`),
  KEY `id_pedido` (`id_pedido`),
  KEY `id_producto` (`id_producto`),
  CONSTRAINT `detalle_pedido_ibfk_1` FOREIGN KEY (`id_pedido`) REFERENCES `pedidos` (`id_pedido`),
  CONSTRAINT `detalle_pedido_ibfk_2` FOREIGN KEY (`id_producto`) REFERENCES `productos` (`id_producto`)
) ENGINE=InnoDB AUTO_INCREMENT=31 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detalle_pedido`
--

LOCK TABLES `detalle_pedido` WRITE;
/*!40000 ALTER TABLE `detalle_pedido` DISABLE KEYS */;
INSERT INTO `detalle_pedido` VALUES (1,1,1,1,35000.00,35000.00),(2,1,4,1,25000.00,25000.00),(3,2,2,1,89000.00,89000.00),(4,3,3,1,120000.00,120000.00),(5,4,1,2,35000.00,70000.00),(6,4,7,1,18000.00,18000.00),(7,5,9,1,150000.00,150000.00),(8,5,10,1,200000.00,200000.00),(9,6,6,1,75000.00,75000.00),(10,7,5,1,45000.00,45000.00),(11,7,8,1,32000.00,32000.00),(15,9,8,1,32000.00,32000.00),(16,1,1,1,35000.00,35000.00),(17,1,4,1,25000.00,25000.00),(18,2,2,1,89000.00,89000.00),(19,3,3,1,120000.00,120000.00),(20,4,1,2,35000.00,70000.00),(21,4,7,1,18000.00,18000.00),(22,5,9,1,150000.00,150000.00),(23,5,10,1,200000.00,200000.00),(24,6,6,1,75000.00,75000.00),(25,7,5,1,45000.00,45000.00),(26,7,8,1,32000.00,32000.00),(27,8,4,2,25000.00,50000.00),(30,9,8,1,32000.00,32000.00);
/*!40000 ALTER TABLE `detalle_pedido` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pagos`
--

DROP TABLE IF EXISTS `pagos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pagos` (
  `id_pago` int NOT NULL AUTO_INCREMENT,
  `id_venta` int NOT NULL,
  `fecha_pago` datetime DEFAULT CURRENT_TIMESTAMP,
  `metodo_pago` varchar(50) NOT NULL,
  `monto` decimal(10,2) NOT NULL,
  `referencia` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id_pago`),
  KEY `id_venta` (`id_venta`),
  CONSTRAINT `pagos_ibfk_1` FOREIGN KEY (`id_venta`) REFERENCES `ventas` (`id_venta`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pagos`
--

LOCK TABLES `pagos` WRITE;
/*!40000 ALTER TABLE `pagos` DISABLE KEYS */;
INSERT INTO `pagos` VALUES (2,2,'2026-05-06 21:02:14','transferencia',89000.00,'TRF-20250501-001'),(3,4,'2026-05-06 21:02:14','tarjeta',88000.00,'TRJ-20250502-007'),(4,5,'2026-05-06 21:02:14','nequi',200000.00,'NEQ-20250502-012'),(5,5,'2026-05-06 21:02:14','efectivo',150000.00,NULL),(6,7,'2026-05-06 21:02:14','nequi',77000.00,'NEQ-20250503-018'),(7,8,'2026-05-06 21:02:14','transferencia',68000.00,'TRF-20250503-025'),(8,9,'2026-05-06 21:02:14','tarjeta',89000.00,'TRJ-20250504-030'),(9,9,'2026-05-06 21:02:14','efectivo',32000.00,NULL);
/*!40000 ALTER TABLE `pagos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pedidos`
--

DROP TABLE IF EXISTS `pedidos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pedidos` (
  `id_pedido` int NOT NULL AUTO_INCREMENT,
  `id_cliente` int NOT NULL,
  `fecha` datetime DEFAULT CURRENT_TIMESTAMP,
  `estado` varchar(30) DEFAULT 'pendiente',
  `observaciones` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_pedido`),
  KEY `id_cliente` (`id_cliente`),
  CONSTRAINT `pedidos_ibfk_1` FOREIGN KEY (`id_cliente`) REFERENCES `clientes` (`id_cliente`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pedidos`
--

LOCK TABLES `pedidos` WRITE;
/*!40000 ALTER TABLE `pedidos` DISABLE KEYS */;
INSERT INTO `pedidos` VALUES (1,1,'2026-05-06 21:02:14','entregado','Entregar en portería'),(2,2,'2026-05-06 21:02:14','entregado',NULL),(3,3,'2026-05-06 21:02:14','procesando','Llamar antes de entregar'),(4,4,'2026-05-06 21:02:14','entregado',NULL),(5,5,'2026-05-06 21:02:14','entregado','Dejar con el vecino'),(6,1,'2026-05-06 21:02:14','pendiente','Segundo pedido de Ana'),(7,6,'2026-05-06 21:02:14','entregado',NULL),(8,7,'2026-05-06 21:02:14','procesando','Confirmar talla antes de enviar'),(9,8,'2026-05-06 21:02:14','entregado',NULL),(10,9,'2026-05-06 21:02:14','cancelado','Cliente canceló'),(11,1,'2026-05-07 13:43:19','entregado','Entregar en portería'),(12,2,'2026-05-07 13:43:19','entregado',NULL),(13,3,'2026-05-07 13:43:19','procesando','Llamar antes de entregar'),(14,4,'2026-05-07 13:43:19','entregado',NULL),(15,5,'2026-05-07 13:43:19','entregado','Dejar con el vecino'),(16,1,'2026-05-07 13:43:19','pendiente','Segundo pedido de Ana'),(17,6,'2026-05-07 13:43:19','entregado',NULL),(18,7,'2026-05-07 13:43:19','procesando','Confirmar talla antes de enviar'),(19,8,'2026-05-07 13:43:19','entregado',NULL),(20,9,'2026-05-07 13:43:19','cancelado','Cliente canceló');
/*!40000 ALTER TABLE `pedidos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `productos`
--

DROP TABLE IF EXISTS `productos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `productos` (
  `id_producto` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `tipo` varchar(50) DEFAULT NULL,
  `precio` decimal(10,2) NOT NULL,
  `descripcion` varchar(255) DEFAULT NULL,
  `estado` varchar(20) DEFAULT 'activo',
  PRIMARY KEY (`id_producto`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `productos`
--

LOCK TABLES `productos` WRITE;
/*!40000 ALTER TABLE `productos` DISABLE KEYS */;
INSERT INTO `productos` VALUES (1,'Camiseta básica','Ropa',35000.00,'Camiseta 100% algodón','activo'),(2,'Pantalón jean','Ropa',89000.00,'Jean slim fit tallas 28-36','activo'),(3,'Tenis deportivos','papel propalcote',120000.00,'','activo'),(4,'Gorra bordada','Accesorios',25000.00,'Gorra con logo JETRO','activo'),(5,'Bolso de tela','Accesorios',45000.00,'Bolso ecológico canvas','activo'),(6,'Sudadera con capucha','Ropa',75000.00,'Sudadera fleece talla S-XL','activo'),(7,'Medias pack x3','Ropa',18000.00,'Pack 3 medias deportivas','activo'),(8,'Cinturón de cuero','Accesorios',32000.00,'Cinturón tallas 32-40','activo'),(9,'Chaqueta impermeable','Ropa',150000.00,'Chaqueta cortaviento','activo'),(10,'Reloj casual','Accesorios',200000.00,'Reloj con correa de silicona','activo'),(11,'Camiseta básica','Ropa',35000.00,'Camiseta 100% algodón','activo'),(12,'Pantalón jean','Ropa',89000.00,'Jean slim fit tallas 28-36','activo'),(13,'Tenis deportivos','Calzado',120000.00,'Tenis para running','activo'),(14,'Gorra bordada','Accesorios',25000.00,'Gorra con logo JETRO','activo'),(15,'Bolso de tela','Accesorios',45000.00,'Bolso ecológico canvas','activo'),(16,'Sudadera con capucha','Ropa',75000.00,'Sudadera fleece talla S-XL','activo'),(17,'Medias pack x3','Ropa',18000.00,'Pack 3 medias deportivas','activo'),(18,'Cinturón de cuero','Accesorios',32000.00,'Cinturón tallas 32-40','activo'),(19,'Chaqueta impermeable','Ropa',150000.00,'Chaqueta cortaviento','activo'),(20,'Reloj casual','Accesorios',200000.00,'Reloj con correa de silicona','activo');
/*!40000 ALTER TABLE `productos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ventas`
--

DROP TABLE IF EXISTS `ventas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ventas` (
  `id_venta` int NOT NULL AUTO_INCREMENT,
  `id_pedido` int NOT NULL,
  `fecha_venta` datetime DEFAULT CURRENT_TIMESTAMP,
  `total` decimal(10,2) NOT NULL,
  `estado` varchar(30) DEFAULT 'pendiente',
  PRIMARY KEY (`id_venta`),
  KEY `id_pedido` (`id_pedido`),
  CONSTRAINT `ventas_ibfk_1` FOREIGN KEY (`id_pedido`) REFERENCES `pedidos` (`id_pedido`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ventas`
--

LOCK TABLES `ventas` WRITE;
/*!40000 ALTER TABLE `ventas` DISABLE KEYS */;
INSERT INTO `ventas` VALUES (2,2,'2026-05-06 21:02:14',89000.00,'pagada'),(3,3,'2026-05-06 21:02:14',120000.00,'pendiente'),(4,4,'2026-05-06 21:02:14',88000.00,'pagada'),(5,5,'2026-05-06 21:02:14',350000.00,'pagada'),(6,6,'2026-05-06 21:02:14',75000.00,'pendiente'),(7,7,'2026-05-06 21:02:14',77000.00,'pagada'),(8,8,'2026-05-06 21:02:14',68000.00,'pagada'),(9,9,'2026-05-06 21:02:14',121000.00,'pagada'),(10,1,'2026-05-07 13:43:19',60000.00,'pagada'),(11,2,'2026-05-07 13:43:19',89000.00,'pagada'),(12,3,'2026-05-07 13:43:19',120000.00,'pendiente'),(13,4,'2026-05-07 13:43:19',88000.00,'pagada'),(14,5,'2026-05-07 13:43:19',350000.00,'pagada'),(15,6,'2026-05-07 13:43:19',75000.00,'pendiente'),(16,7,'2026-05-07 13:43:19',77000.00,'pagada'),(17,8,'2026-05-07 13:43:19',68000.00,'pagada'),(18,9,'2026-05-07 13:43:19',121000.00,'pagada');
/*!40000 ALTER TABLE `ventas` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-11 21:34:16
