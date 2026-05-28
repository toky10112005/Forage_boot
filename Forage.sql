-- MySQL dump 10.13  Distrib 8.0.45, for Linux (x86_64)
--
-- Host: localhost    Database: Forage
-- ------------------------------------------------------
-- Server version	8.0.45-0ubuntu0.24.04.1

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

DROP DATABASE IF EXISTS `Forage`;
CREATE DATABASE `Forage` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */;
USE `Forage`;

DROP TABLE IF EXISTS `Employee`;

CREATE TABLE `Employee` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

LOCK TABLES `Employee` WRITE;
INSERT INTO `Employee` VALUES (1,'joda');
UNLOCK TABLES;

--
-- Table structure for table `Commune`
--

DROP TABLE IF EXISTS `Commune`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Commune` (
  `id` int NOT NULL AUTO_INCREMENT,
  `id_district` int DEFAULT NULL,
  `libelle` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `id_district` (`id_district`),
  CONSTRAINT `Commune_ibfk_1` FOREIGN KEY (`id_district`) REFERENCES `District` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=60 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Commune`
--

LOCK TABLES `Commune` WRITE;
/*!40000 ALTER TABLE `Commune` DISABLE KEYS */;
INSERT INTO `Commune` VALUES (1,1,'Isoraka'),(2,1,'Analakely'),(3,1,'Ankadimbahoaka'),(4,1,'Anosibe'),(5,1,'Andohalo'),(6,2,'Ivato'),(7,2,'Alakamisy Ambohijato'),(8,2,'Ambohitrimanjaka'),(9,2,'Ambohimanarina'),(10,2,'Ambohimalaza'),(11,3,'Andramasina'),(12,3,'Ampangabe'),(13,3,'Anjoma Ramartina'),(14,3,'Anjoma Betoetra'),(15,3,'Andohariana'),(16,4,'Anjozorobe'),(17,4,'Alakamisy Anativolo'),(18,4,'Ambatomanga'),(19,4,'Andranomanelatra'),(20,4,'Ankazobe'),(21,5,'Antananarivo-Atsimondrano'),(22,5,'Alasora'),(23,5,'Ambohidrapeto'),(24,5,'Ampitatafika'),(25,5,'Andoharanofotsy'),(26,6,'Antananarivo-Avaradrano'),(27,6,'Alatsinainy Ambazaha'),(28,6,'Ambohimanarina'),(29,6,'Ambohimalaza'),(30,6,'Ambohitrimanjaka'),(31,7,'Antananarivo-Renivohitra'),(32,7,'Ankazobe'),(33,7,'Andramasina'),(34,7,'Anjozorobe'),(35,7,'Antananarivo-Atsimondrano'),(36,8,'Antsirabe I'),(37,8,'Antsirabe II'),(38,8,'Betafo'),(39,8,'Manandriana'),(40,8,'Mandoto'),(41,8,'Vakinankaratra'),(42,9,'Arivonimamo'),(43,9,'Miarinarivo'),(44,9,'Soavinandriana'),(45,9,'Analavory'),(46,9,'Itasy'),(47,10,'Tsiroanomandidy'),(48,11,'Boriziny-Vaovao'),(49,11,'Maroantsetra'),(50,11,'Mandritsara'),(51,12,'Toliara I'),(52,12,'Toliara II'),(53,12,'Ampanihy'),(54,12,'Benenitra'),(55,13,'Sambava'),(56,13,'Andapa'),(57,14,'Farafangana'),(58,14,'Vangaindrano'),(59,14,'Ivohibe');
/*!40000 ALTER TABLE `Commune` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Demande`
--

DROP TABLE IF EXISTS `Demande`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Demande` (
  `id` int NOT NULL AUTO_INCREMENT,
  `id_employee` int DEFAULT NULL,
  `dateDemande` datetime(6) DEFAULT NULL,
  `lieu` varchar(255) DEFAULT NULL,
  `personne` varchar(255) DEFAULT NULL,
  `region` varchar(255) DEFAULT NULL,
  `reference` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;


--
-- Table structure for table `DemandeStatus`
--

DROP TABLE IF EXISTS `DemandeStatus`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `DemandeStatus` (
  `id` int NOT NULL AUTO_INCREMENT,
  `demande_id` int DEFAULT NULL,
  `status_id` int DEFAULT '1',
  `datemutation` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `demande_id` (`demande_id`),
  KEY `status_id` (`status_id`),
  CONSTRAINT `DemandeStatus_ibfk_1` FOREIGN KEY (`demande_id`) REFERENCES `Demande` (`id`),
  CONSTRAINT `DemandeStatus_ibfk_2` FOREIGN KEY (`status_id`) REFERENCES `Status` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `DemandeStatus`
--

LOCK TABLES `DemandeStatus` WRITE;
/*!40000 ALTER TABLE `DemandeStatus` DISABLE KEYS */;
/*!40000 ALTER TABLE `DemandeStatus` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Devis`
--

DROP TABLE IF EXISTS `Devis`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Devis` (
  `id` int NOT NULL AUTO_INCREMENT,
  `id_demande` int DEFAULT NULL,
  `dateDevis` date DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `id_demande` (`id_demande`),
  CONSTRAINT `Devis_ibfk_1` FOREIGN KEY (`id_demande`) REFERENCES `Demande` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Devis`
--

LOCK TABLES `Devis` WRITE;
/*!40000 ALTER TABLE `Devis` DISABLE KEYS */;
/*!40000 ALTER TABLE `Devis` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `DevisDetails`
--

DROP TABLE IF EXISTS `DevisDetails`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `DevisDetails` (
  `id` int NOT NULL AUTO_INCREMENT,
  `libelle` varchar(255) NOT NULL,
  `quantite` int NOT NULL,
  `PU` decimal(10,2) NOT NULL,
  `Montant` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `DevisDetails`
--

LOCK TABLES `DevisDetails` WRITE;
/*!40000 ALTER TABLE `DevisDetails` DISABLE KEYS */;
/*!40000 ALTER TABLE `DevisDetails` ENABLE KEYS */;
UNLOCK TABLES;


--
-- Table structure for table `District`
--

DROP TABLE IF EXISTS `District`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `District` (
  `id` int NOT NULL AUTO_INCREMENT,
  `id_region` int DEFAULT NULL,
  `libelle` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `id_region` (`id_region`),
  CONSTRAINT `District_ibfk_1` FOREIGN KEY (`id_region`) REFERENCES `Region` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=52 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `District`
--

LOCK TABLES `District` WRITE;
/*!40000 ALTER TABLE `District` DISABLE KEYS */;
INSERT INTO `District` VALUES (1,1,'Antananarivo'),(2,1,'Ambohidratrimo'),(3,1,'Andramasina'),(4,1,'Anjozorobe'),(5,1,'Antananarivo-Atsimondrano'),(6,1,'Antananarivo-Avaradrano'),(7,1,'Antananarivo-Renivohitra'),(8,2,'Antsirabe I'),(9,2,'Antsirabe II'),(10,2,'Betafo'),(11,2,'Manandriana'),(12,2,'Mandoto'),(13,2,'Vakinankaratra'),(14,3,'Arivonimamo'),(15,3,'Miarinarivo'),(16,3,'Soavinandriana'),(17,3,'Analavory'),(18,3,'Itasy'),(19,4,'Tsiroanomandidy'),(20,4,'Bongolava'),(21,4,'Fenoarivo-Afovoany'),(22,4,'Kandreho'),(23,4,'Maevatanana'),(24,5,'Ambatondrazaka'),(25,5,'Amparafaravola'),(26,5,'Andilamena'),(27,5,'Anosibe An\'ala'),(28,5,'Anosiarivo'),(29,5,'Atsinanana'),(30,5,'Atsinanana'),(31,5,'Atsinanana'),(32,6,'Andapa'),(33,6,'Antalaha'),(34,6,'Sambava'),(35,6,'Vohemar'),(36,7,'Antsiranana I'),(37,7,'Antsiranana II'),(38,7,'Ambanja'),(39,7,'Ambilobe'),(40,7,'Andapa'),(41,7,'Ankazobe'),(42,8,'Befandriana-Nord'),(43,8,'Befandriana-Sud'),(44,8,'Boriziny-Vaovao'),(45,8,'Maroantsetra'),(46,8,'Mandritsara'),(47,8,'Sambava'),(48,9,'Mahajanga I'),(49,9,'Mahajanga II'),(50,9,'Ambato-Boeni'),(51,9,'Boeny');
/*!40000 ALTER TABLE `District` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `LieuForage`
--

DROP TABLE IF EXISTS `LieuForage`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;

CREATE TABLE `LieuForage` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `id_demande` int NOT NULL,
  `id_region` bigint DEFAULT NULL,
  `id_district` bigint DEFAULT NULL,
  `id_commune` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `id_demande` (`id_demande`),
  KEY `id_region` (`id_region`),
  KEY `id_district` (`id_district`),
  KEY `id_commune` (`id_commune`),
  CONSTRAINT `LieuForage_ibfk_1` FOREIGN KEY (`id_demande`) REFERENCES `Demande` (`id`),
  CONSTRAINT `LieuForage_ibfk_2` FOREIGN KEY (`id_region`) REFERENCES `Region` (`id`),
  CONSTRAINT `LieuForage_ibfk_3` FOREIGN KEY (`id_district`) REFERENCES `District` (`id`),
  CONSTRAINT `LieuForage_ibfk_4` FOREIGN KEY (`id_commune`) REFERENCES `Commune` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;


--
-- Table structure for table `Personne`
--

DROP TABLE IF EXISTS `Personne`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Personne` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `Region`
--

DROP TABLE IF EXISTS `Region`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Region` (
  `id` int NOT NULL AUTO_INCREMENT,
  `libelle` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Region`
--

LOCK TABLES `Region` WRITE;
/*!40000 ALTER TABLE `Region` DISABLE KEYS */;
INSERT INTO `Region` VALUES (1,'Analamanga'),(2,'Vakinankaratra'),(3,'Itasy'),(4,'Bongolava'),(5,'Alaotra Mangoro'),(6,'Sava'),(7,'Diana'),(8,'Sofia'),(9,'Boeny'),(10,'Melaky'),(11,'Menabe'),(12,'Atsimo Andrefana'),(13,'Androy'),(14,'Anosy');
/*!40000 ALTER TABLE `Region` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Status`
--

DROP TABLE IF EXISTS `Status`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Status` (
  `id` int NOT NULL AUTO_INCREMENT,
  `libelle` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Status`
--

LOCK TABLES `Status` WRITE;
/*!40000 ALTER TABLE `Status` DISABLE KEYS */;
INSERT INTO `Status` VALUES (1,'Créer'),(2,'Terminé'),(3,'Rejeté');
/*!40000 ALTER TABLE `Status` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-27  9:00:39
