-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Nov 12, 2025 at 05:49 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `pbo_2310010469`
--

-- --------------------------------------------------------

--
-- Table structure for table `calon_istri`
--

CREATE TABLE `calon_istri` (
  `id_calonistri` int(15) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `tgl_lahir` varchar(100) NOT NULL,
  `pekerjaan` varchar(100) NOT NULL,
  `alamat` varchar(100) NOT NULL,
  `telp` varchar(15) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `calon_istri`
--

INSERT INTO `calon_istri` (`id_calonistri`, `nama`, `tgl_lahir`, `pekerjaan`, `alamat`, `telp`) VALUES
(1, 'bima', 'gufu', 'hfydychv', 'hydycych', '08999'),
(3, 'bima', '11 juni', 'tani', 'hydycych', '08999');

-- --------------------------------------------------------

--
-- Table structure for table `calon_suami`
--

CREATE TABLE `calon_suami` (
  `id_calonsuami` varchar(10) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `tgl_lahir` varchar(100) NOT NULL,
  `pekerjaan` varchar(100) NOT NULL,
  `alamat` varchar(100) NOT NULL,
  `telp` varchar(15) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `calon_suami`
--

INSERT INTO `calon_suami` (`id_calonsuami`, `nama`, `tgl_lahir`, `pekerjaan`, `alamat`, `telp`) VALUES
('11', 'bima', '2222', 'tani', 'hiu ', '088888');

-- --------------------------------------------------------

--
-- Table structure for table `jadwal`
--

CREATE TABLE `jadwal` (
  `id_jadwal` int(15) NOT NULL,
  `id_calonsuami` int(15) NOT NULL,
  `id_calonistri` int(15) NOT NULL,
  `tgl_akad` varchar(100) NOT NULL,
  `tmp_akad` varchar(100) NOT NULL,
  `id_penghulu` int(15) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `jadwal`
--

INSERT INTO `jadwal` (`id_jadwal`, `id_calonsuami`, `id_calonistri`, `tgl_akad`, `tmp_akad`, `id_penghulu`) VALUES
(1, 111, 222, '333', 'asmara', 444);

-- --------------------------------------------------------

--
-- Table structure for table `penghulu`
--

CREATE TABLE `penghulu` (
  `id_penghulu` int(15) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `alamat` varchar(100) NOT NULL,
  `telp` varchar(15) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `penghulu`
--

INSERT INTO `penghulu` (`id_penghulu`, `nama`, `alamat`, `telp`) VALUES
(22, '33okokoko', '444', '111');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `calon_istri`
--
ALTER TABLE `calon_istri`
  ADD PRIMARY KEY (`id_calonistri`);

--
-- Indexes for table `calon_suami`
--
ALTER TABLE `calon_suami`
  ADD PRIMARY KEY (`id_calonsuami`);

--
-- Indexes for table `jadwal`
--
ALTER TABLE `jadwal`
  ADD PRIMARY KEY (`id_jadwal`);

--
-- Indexes for table `penghulu`
--
ALTER TABLE `penghulu`
  ADD PRIMARY KEY (`id_penghulu`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
