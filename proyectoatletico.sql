CREATE DATABASE  IF NOT EXISTS `proyectoatletico` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `proyectoatletico`;
-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: proyectoatletico
-- ------------------------------------------------------
-- Server version	8.4.9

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
-- Table structure for table `jugadores`
--

DROP TABLE IF EXISTS `jugadores`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `jugadores` (
  `dorsal_jugador` varchar(10) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `apellido` varchar(50) NOT NULL,
  `posicion` varchar(30) NOT NULL,
  `fecha_vencimiento` date DEFAULT NULL,
  `lesionado` tinyint(1) NOT NULL DEFAULT '0',
  PRIMARY KEY (`dorsal_jugador`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jugadores`
--

LOCK TABLES `jugadores` WRITE;
/*!40000 ALTER TABLE `jugadores` DISABLE KEYS */;
INSERT INTO `jugadores` VALUES ('1','Juan','Musso','Portero','2026-06-30',0),('10','Álex','Baena','Centrocampista','2030-06-30',0),('11','Thiago','Almada','Delantero','2030-06-30',0),('13','Jan','Oblak','Portero','2028-06-30',0),('14','Marcos','Llorente','Centrocampista','2027-06-30',0),('15','Clément','Lenglet','Defensa','2027-06-30',0),('16','Nahuel','Molina','Defensa','2027-06-30',0),('17','Dávid','Hancko','Defensa','2030-06-30',0),('18','Marc','Pubill','Defensa','2030-06-30',0),('19','Julián','Álvarez','Delantero','2030-06-30',0),('2','José María','Giménez','Defensa','2028-06-30',1),('20','Giuliano','Simeone','Centrocampista','2028-06-30',0),('21','Obed','Vargas','Centrocampista','2030-06-30',0),('22','Ademola','Lookman','Delantero','2030-06-30',0),('23','Nicolás','González','Centrocampista','2029-06-30',0),('24','Robin','Le Normand','Defensa','2029-06-30',0),('3','Matteo','Ruggeri','Defensa','2030-06-30',0),('4','Rodrigo','Mendoza','Centrocampista','2029-06-30',0),('5','Johnny','Cardoso','Centrocampista','2030-06-30',0),('6','Koke','Resurrección','Centrocampista','2026-06-30',0),('7','Antoine','Griezmann','Delantero','2026-06-30',0),('8','Pablo','Barrios','Centrocampista','2030-06-30',0),('9','Alexander','Sørloth','Delantero','2028-06-30',0);
/*!40000 ALTER TABLE `jugadores` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jugadores_partidos`
--

DROP TABLE IF EXISTS `jugadores_partidos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `jugadores_partidos` (
  `dorsal_jugador` varchar(10) NOT NULL,
  `id_partido` varchar(20) NOT NULL,
  `goles_marcados` int DEFAULT '0',
  `tarjetas_amarillas` int DEFAULT '0',
  PRIMARY KEY (`dorsal_jugador`,`id_partido`),
  KEY `fk_jp_partido` (`id_partido`),
  CONSTRAINT `fk_jp_jugador` FOREIGN KEY (`dorsal_jugador`) REFERENCES `jugadores` (`dorsal_jugador`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_jp_partido` FOREIGN KEY (`id_partido`) REFERENCES `partidos` (`id_partido`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jugadores_partidos`
--

LOCK TABLES `jugadores_partidos` WRITE;
/*!40000 ALTER TABLE `jugadores_partidos` DISABLE KEYS */;
INSERT INTO `jugadores_partidos` VALUES ('10','P004',1,0),('13','P001',0,0),('13','P002',0,0),('13','P003',0,0),('13','P008',0,0),('14','P002',1,1),('14','P005',1,0),('14','P008',0,1),('16','P005',0,1),('18','P006',2,1),('19','P001',1,0),('19','P002',2,0),('19','P004',1,0),('19','P006',1,0),('19','P008',2,0),('2','P001',0,1),('2','P004',0,0),('24','P002',0,1),('24','P006',0,1),('5','P003',3,1),('6','P001',0,1),('6','P004',0,1),('6','P007',0,1),('7','P001',1,0),('7','P002',0,0),('7','P003',1,0),('7','P005',2,0),('7','P007',1,0),('7','P008',1,0),('8','P003',0,1),('8','P007',1,0),('9','P003',2,0),('9','P006',1,0);
/*!40000 ALTER TABLE `jugadores_partidos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `partidos`
--

DROP TABLE IF EXISTS `partidos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `partidos` (
  `id_partido` varchar(20) NOT NULL,
  `rival` varchar(100) NOT NULL,
  `competicion` varchar(100) NOT NULL,
  `fecha_partido` date NOT NULL,
  PRIMARY KEY (`id_partido`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `partidos`
--

LOCK TABLES `partidos` WRITE;
/*!40000 ALTER TABLE `partidos` DISABLE KEYS */;
INSERT INTO `partidos` VALUES ('P001','Real Madrid','LaLiga','2025-09-28'),('P002','FC Barcelona','LaLiga','2025-11-09'),('P003','Sevilla FC','Copa del Rey','2026-01-15'),('P004','Athletic Club','LaLiga','2025-12-07'),('P005','Real Betis','LaLiga','2026-02-08'),('P006','Villarreal CF','LaLiga','2026-03-01'),('P007','Valencia CF','LaLiga','2026-03-15'),('P008','Real Sociedad','LaLiga','2026-04-12'),('P009','Betis','LaLiga','2026-11-02');
/*!40000 ALTER TABLE `partidos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuarios`
--

DROP TABLE IF EXISTS `usuarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuarios` (
  `nombre` varchar(25) NOT NULL,
  `password` varchar(25) DEFAULT NULL,
  PRIMARY KEY (`nombre`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuarios`
--

LOCK TABLES `usuarios` WRITE;
/*!40000 ALTER TABLE `usuarios` DISABLE KEYS */;
INSERT INTO `usuarios` VALUES ('Cholo','1234');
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

-- Dump completed on 2026-11-27  3:29:16
