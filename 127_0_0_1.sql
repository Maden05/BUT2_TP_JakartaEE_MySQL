-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le : ven. 27 juin 2025 à 11:10
-- Version du serveur : 10.4.32-MariaDB
-- Version de PHP : 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `jee_m`
--
CREATE DATABASE IF NOT EXISTS `jee_m` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `jee_m`;

-- --------------------------------------------------------

--
-- Structure de la table `histo_horner`
--

CREATE TABLE `histo_horner` (
  `id` int(11) NOT NULL,
  `a` double NOT NULL,
  `b` double NOT NULL,
  `c` double NOT NULL,
  `x0` double NOT NULL,
  `resultat` double NOT NULL,
  `user_id` int(11) NOT NULL,
  `date_calcul` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `histo_horner`
--

INSERT INTO `histo_horner` (`id`, `a`, `b`, `c`, `x0`, `resultat`, `user_id`, `date_calcul`) VALUES
(22, 8, 8, 8, 8, 584, 1, '2025-06-26 21:53:07'),
(24, -1, 2, 1, 2, 1, 1, '2025-06-27 07:42:04'),
(25, -1, 2, 1, 2, 1, 1, '2025-06-27 07:42:06'),
(26, -1, 2, 1, 2, 1, 1, '2025-06-27 07:42:06'),
(27, -1, 2, 1, 2, 1, 1, '2025-06-27 07:42:07'),
(28, -1, 2, 1, 2, 1, 1, '2025-06-27 07:42:07'),
(29, 4, 5, 45, 5, 170, 1, '2025-06-27 08:40:33'),
(30, 77, 7, 8, 88, 596912, 1, '2025-06-27 08:42:20'),
(32, 8, 8, 8, 8, 584, 1, '2025-06-27 09:04:51'),
(33, 8, 7, 6, 5, 241, 1, '2025-06-27 09:08:06');

-- --------------------------------------------------------

--
-- Structure de la table `user`
--

CREATE TABLE `user` (
  `user_id` int(11) NOT NULL,
  `login` varchar(40) NOT NULL,
  `mdp` varchar(40) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `user`
--

INSERT INTO `user` (`user_id`, `login`, `mdp`) VALUES
(1, 'user', 'ee11cbb19052e40b07aac0ca060c23ee');

--
-- Index pour les tables déchargées
--

--
-- Index pour la table `histo_horner`
--
ALTER TABLE `histo_horner`
  ADD PRIMARY KEY (`id`);

--
-- Index pour la table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`user_id`);

--
-- AUTO_INCREMENT pour les tables déchargées
--

--
-- AUTO_INCREMENT pour la table `histo_horner`
--
ALTER TABLE `histo_horner`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=34;

--
-- AUTO_INCREMENT pour la table `user`
--
ALTER TABLE `user`
  MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
