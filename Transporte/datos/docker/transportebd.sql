-- MySQL dump 10.13  Distrib 8.0.46, for Linux (x86_64)
--
-- Host: localhost    Database: transportebd
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `asistencia`
--

DROP TABLE IF EXISTS `asistencia`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `asistencia` (
  `id` int NOT NULL AUTO_INCREMENT,
  `cedula_usuario` varchar(20) DEFAULT NULL,
  `codigo_ruta` varchar(20) DEFAULT NULL,
  `fecha` varchar(20) DEFAULT NULL,
  `hora_abordaje` varchar(30) DEFAULT NULL,
  `estado` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `asistencia`
--

LOCK TABLES `asistencia` WRITE;
/*!40000 ALTER TABLE `asistencia` DISABLE KEYS */;
INSERT INTO `asistencia` VALUES (1,'1723456789','R-01','2026-12-20','06:32','Presente'),(2,'1724567890','R-02','2026-12-20','07:05','Presente'),(3,'1725678901','R-03','2026-12-20','06:58','Atrasado'),(4,'1726789012','R-04','2026-12-20','06:30','Presente'),(5,'1727890123','R-05','2026-12-20','Sin registro','Ausente'),(6,'1728901234','R-06','2026-12-20','06:41','Presente'),(7,'1729012345','R-07','2026-12-20','07:15','Atrasado'),(8,'1730123456','R-08','2026-12-20','06:45','Presente'),(9,'1731234567','R-09','2026-12-20','Sin registro','Ausente'),(10,'1732345678','R-10','2026-12-20','06:33','Presente');
/*!40000 ALTER TABLE `asistencia` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `contrato_pago`
--

DROP TABLE IF EXISTS `contrato_pago`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `contrato_pago` (
  `numero_contrato` varchar(20) NOT NULL,
  `cedula_usuario` varchar(20) DEFAULT NULL,
  `monto_mensual` varchar(20) DEFAULT NULL,
  `fecha_pago` varchar(30) DEFAULT NULL,
  `estado_pago` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`numero_contrato`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `contrato_pago`
--

LOCK TABLES `contrato_pago` WRITE;
/*!40000 ALTER TABLE `contrato_pago` DISABLE KEYS */;
INSERT INTO `contrato_pago` VALUES ('CTR-001','1723456789','$45.00','2026-12-03','Pagado a tiempo (hasta el 5)'),('CTR-002','1724567890','$45.00','2026-12-05','Pagado a tiempo (hasta el 5)'),('CTR-003','1725678901','$50.00','2026-12-08','Atrasado (paso el 5)'),('CTR-004','1726789012','$45.00','2026-12-02','Pagado a tiempo (hasta el 5)'),('CTR-005','1727890123','$50.00','Sin pago','Pendiente (vencido)'),('CTR-006','1728901234','$45.00','2026-12-04','Pagado a tiempo (hasta el 5)'),('CTR-007','1729012345','$45.00','2026-12-07','Atrasado (paso el 5)'),('CTR-008','1730123456','$40.00','2026-12-01','Pagado a tiempo (hasta el 5)'),('CTR-009','1731234567','$45.00','Sin pago','Pendiente (vencido)'),('CTR-010','1732345678','$40.00','2026-12-05','Pagado a tiempo (hasta el 5)');
/*!40000 ALTER TABLE `contrato_pago` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `instituciones`
--

DROP TABLE IF EXISTS `instituciones`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `instituciones` (
  `id` int NOT NULL AUTO_INCREMENT,
  `institucion` varchar(150) DEFAULT NULL,
  `cedula_usuario` varchar(20) DEFAULT NULL,
  `destino_inicio` varchar(150) DEFAULT NULL,
  `destino_final` varchar(150) DEFAULT NULL,
  `horario` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `instituciones`
--

LOCK TABLES `instituciones` WRITE;
/*!40000 ALTER TABLE `instituciones` DISABLE KEYS */;
INSERT INTO `instituciones` VALUES (1,'Unidad Educativa Central','1723456789','Guamani - Av. Maldonado y Calle S51','Campus Principal','06:30 - 14:00'),(2,'Instituto Tecnologico del Sur','1724567890','Caupicho - Av. Leonidas Dubles','Sede Sur','07:00 - 15:30');
/*!40000 ALTER TABLE `instituciones` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `rutas`
--

DROP TABLE IF EXISTS `rutas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `rutas` (
  `codigo_ruta` varchar(20) NOT NULL,
  `nombre_ruta` varchar(150) DEFAULT NULL,
  `destino_inicio` varchar(150) DEFAULT NULL,
  `destino_final` varchar(150) DEFAULT NULL,
  `horario` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`codigo_ruta`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `rutas`
--

LOCK TABLES `rutas` WRITE;
/*!40000 ALTER TABLE `rutas` DISABLE KEYS */;
INSERT INTO `rutas` VALUES ('R-01','Linea Sur 1 - Guamani','Guamani - Av. Maldonado y Calle S51','Campus Principal','06:30 - 14:00'),('R-02','Linea Sur 2 - Caupicho','Caupicho - Av. Leonidas Dubles','Sede Sur','07:00 - 15:30'),('R-03','Linea Sur 3 - La Ecuatoriana','La Ecuatoriana - Av. Camilo Ponce Enriquez','Unidad Educativa Central','06:45 - 14:00'),('R-04','Linea Sur 4 - Quitumbe','Quitumbe - Av. Lira Nan y Condor Nan','Unidad Educativa Central','06:30 - 13:30'),('R-05','Linea Sur 5 - Chillogallo','Chillogallo - Av. Mariscal Sucre y Calle Buena Ventura','Instituto Tecnologico del Sur','07:00 - 15:00'),('R-06','Linea Sur 6 - Las Cuadras','Las Cuadras - Av. Rumichaca Nan','Unidad Educativa Central','06:40 - 14:00'),('R-07','Linea Sur 7 - Solanda','Solanda - Av. Cardenal de la Torre y J','Instituto Tecnologico del Sur','07:00 - 15:30'),('R-08','Linea Sur 8 - La Gatazo','La Gatazo - Av. Teniente Hugo Ortiz','Unidad Educativa Central','06:45 - 14:00'),('R-09','Linea Sur 9 - Mayorista','Mayorista - Av. Ajavi y Calle Hernandez de Giron','Instituto Tecnologico del Sur','07:00 - 15:00'),('R-10','Linea Sur 10 - San Bartolo','San Bartolo - Av. Maldonado y Calle Urdaneta','Unidad Educativa Central','06:30 - 14:00');
/*!40000 ALTER TABLE `rutas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuarios`
--

DROP TABLE IF EXISTS `usuarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuarios` (
  `cedula` varchar(20) NOT NULL,
  `usuario` varchar(100) DEFAULT NULL,
  `edad` varchar(10) DEFAULT NULL,
  `ruta` varchar(150) DEFAULT NULL,
  `registro_de_pago` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`cedula`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuarios`
--

LOCK TABLES `usuarios` WRITE;
/*!40000 ALTER TABLE `usuarios` DISABLE KEYS */;
INSERT INTO `usuarios` VALUES ('1723456789','Mateo Paredes','14','Guamani - Av. Maldonado y Calle S51','Pagado a tiempo (hasta el 5)'),('1724567890','Sofia Villacis','12','Caupicho - Av. Leonidas Dubles','Pagado a tiempo (hasta el 5)'),('1725678901','Sebastian Morales','16','La Ecuatoriana - Av. Camilo Ponce Enriquez','Atrasado (paso el 5)'),('1726789012','Valentina Cedeno','10','Quitumbe - Av. Lira Nan y Condor Nan','Pagado a tiempo (hasta el 5)'),('1727890123','Alejandro Zambrano','15','Chillogallo - Av. Mariscal Sucre y Calle Buena Ventura','Pendiente (vencido)'),('1728901234','Camila Benitez','11','Las Cuadras - Av. Rumichaca Nan','Pagado a tiempo (hasta el 5)'),('1729012345','Diego Espinosa','17','Solanda - Av. Cardenal de la Torre y J','Atrasado (paso el 5)'),('1730123456','Lucia Andrade','13','La Gatazo - Av. Teniente Hugo Ortiz','Pagado a tiempo (hasta el 5)'),('1731234567','Nicolas Guerrero','9','Mayorista - Av. Ajavi y Calle Hernandez de Giron','Pendiente (vencido)'),('1732345678','Gabriela Salazar','16','San Bartolo - Av. Maldonado y Calle Urdaneta','Pagado a tiempo (hasta el 5)');
/*!40000 ALTER TABLE `usuarios` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-23  4:24:12
