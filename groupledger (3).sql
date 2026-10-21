-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Oct 21, 2026 at 10:56 AM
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
-- Database: `groupledger`
--

-- --------------------------------------------------------

--
-- Table structure for table `assignments`
--

DROP TABLE IF EXISTS `assignments`;
CREATE TABLE `assignments` (
  `id` int(11) NOT NULL,
  `title` varchar(200) DEFAULT NULL,
  `description` varchar(1000) DEFAULT NULL,
  `deadline` date DEFAULT NULL,
  `lecturer_id` int(11) DEFAULT NULL,
  `status` enum('OPEN','CLOSED') DEFAULT NULL,
  `class_id` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `assignments`
--

INSERT INTO `assignments` (`id`, `title`, `description`, `deadline`, `lecturer_id`, `status`, `class_id`) VALUES
(1, 'Dynamic Web Programming JEE Application-Food Delivery Marketplace', 'Build an application using JSPs, Servlets, JDBC, DAOs,following the MVC Architecture', '2026-10-25', 3, NULL, 1);

-- --------------------------------------------------------

--
-- Table structure for table `assignment_submissions`
--

DROP TABLE IF EXISTS `assignment_submissions`;
CREATE TABLE `assignment_submissions` (
  `id` int(11) NOT NULL,
  `assignment_id` int(11) NOT NULL,
  `group_id` int(11) NOT NULL,
  `submitted_by` int(11) NOT NULL,
  `document_link` varchar(500) NOT NULL,
  `notes` text DEFAULT NULL,
  `submitted_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `status` enum('PENDING','APPROVED','CHANGES_REQUESTED') NOT NULL DEFAULT 'PENDING',
  `feedback` text DEFAULT NULL,
  `reviewed_by` int(11) DEFAULT NULL,
  `reviewed_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `classes`
--

DROP TABLE IF EXISTS `classes`;
CREATE TABLE `classes` (
  `id` int(11) NOT NULL,
  `institution_id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `classes`
--

INSERT INTO `classes` (`id`, `institution_id`, `name`) VALUES
(1, 1, 'CEE2');

-- --------------------------------------------------------

--
-- Table structure for table `group_members`
--

DROP TABLE IF EXISTS `group_members`;
CREATE TABLE `group_members` (
  `group_id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `member_role` enum('leader','member') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `group_members`
--

INSERT INTO `group_members` (`group_id`, `user_id`, `member_role`) VALUES
(1, 4, 'member'),
(1, 5, 'member'),
(1, 6, 'member'),
(1, 7, 'member'),
(1, 8, 'leader');

-- --------------------------------------------------------

--
-- Table structure for table `institutions`
--

DROP TABLE IF EXISTS `institutions`;
CREATE TABLE `institutions` (
  `id` int(11) NOT NULL,
  `name` varchar(150) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `institutions`
--

INSERT INTO `institutions` (`id`, `name`) VALUES
(1, 'Demo University');

-- --------------------------------------------------------

--
-- Table structure for table `project_groups`
--

DROP TABLE IF EXISTS `project_groups`;
CREATE TABLE `project_groups` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `assignment_id` int(11) DEFAULT NULL,
  `status` enum('IN_PROGRESS','PENDING_LECTURER_APRROVAL','REVISION_REQUIRED','COMPLETED') NOT NULL DEFAULT 'IN_PROGRESS',
  `feedback` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `project_groups`
--

INSERT INTO `project_groups` (`id`, `name`, `assignment_id`, `status`, `feedback`) VALUES
(1, 'Group 1', 1, 'IN_PROGRESS', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `tasks`
--

DROP TABLE IF EXISTS `tasks`;
CREATE TABLE `tasks` (
  `id` int(11) NOT NULL,
  `group_id` int(11) NOT NULL,
  `name` varchar(150) NOT NULL,
  `description` text DEFAULT NULL,
  `assigned_to` int(11) DEFAULT NULL,
  `points` int(11) NOT NULL DEFAULT 10,
  `status` enum('PENDING','IN_PROGRESS','PENDING_LEADER_APPROVAL','REVISION_REQUIRED','COMPLETED') NOT NULL DEFAULT 'PENDING',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tasks`
--

INSERT INTO `tasks` (`id`, `group_id`, `name`, `description`, `assigned_to`, `points`, `status`, `created_at`) VALUES
(1, 1, 'Database Design', NULL, 4, 20, 'COMPLETED', '2026-10-21 05:31:32'),
(2, 1, 'Login System', NULL, 8, 15, 'COMPLETED', '2026-10-21 05:36:00'),
(3, 1, 'Dashboard UI', NULL, 5, 25, 'PENDING', '2026-10-21 05:37:08'),
(4, 1, 'Testing', NULL, 6, 10, 'PENDING', '2026-10-21 05:40:41'),
(5, 1, 'Documentation', NULL, 4, 10, 'PENDING', '2026-10-21 05:42:50');

-- --------------------------------------------------------

--
-- Table structure for table `task_submissions`
--

DROP TABLE IF EXISTS `task_submissions`;
CREATE TABLE `task_submissions` (
  `id` int(11) NOT NULL,
  `task_id` int(11) NOT NULL,
  `student_id` int(11) NOT NULL,
  `description` text NOT NULL,
  `evidence_link` varchar(500) DEFAULT NULL,
  `submitted_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `review_status` enum('PENDING','APPROVED','REJECTED') NOT NULL DEFAULT 'PENDING',
  `reviewed_by` int(11) DEFAULT NULL,
  `reviewed_at` timestamp NULL DEFAULT NULL,
  `feedback` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `task_submissions`
--

INSERT INTO `task_submissions` (`id`, `task_id`, `student_id`, `description`, `evidence_link`, `submitted_at`, `review_status`, `reviewed_by`, `reviewed_at`, `feedback`) VALUES
(1, 1, 4, 'I defined the database models  and the DAOs', 'https://github.com/groupledger/java/com/groupledger/dao', '2026-10-21 05:56:24', 'REJECTED', 8, '2026-10-21 06:08:36', 'THe link is not clickable!!'),
(2, 2, 8, 'Built the loginServlet that receives the login request send by the user checks if the password entered by the user matches the password hash stored in the database and if the email matches the one stored in the database he is granted access to the apprioriate JSPs determimed by the AuthFilter also built the login.jsp', 'https://github.com/groupledger/java/com/groupledger/servlet/LoginServlet', '2026-10-21 06:07:10', 'REJECTED', 3, '2026-10-21 08:10:26', 'Add a clickable link https://github.com/DevP50/group-ledger/blob/main/src/main/java/com/groupledger/servlet/LoginServlet.java'),
(3, 2, 8, 'I made the loginservlet the dao that inserts the user into the system, the filter the redirects the user to the appropriate jsp file depending on the role and the login view(login jsp)', 'https://github.com/DevP50/group-ledger/blob/main/src/main/java/com/groupledger/servlet/LoginServlet.java', '2026-10-21 08:13:30', 'APPROVED', 3, '2026-10-21 08:20:03', ''),
(4, 1, 4, 'I configured the database connection between the MySQL JDBC Driverand the MySQL server  using DBUtil.java and also implemented the various DAOs which serve as an interface for the JDBC and the MySQL server to communicate between each other', 'https://github.com/DevP50/group-ledger/tree/main/src/main/java/com/groupledger/dao', '2026-10-21 08:28:26', 'APPROVED', 8, '2026-10-21 08:31:16', '');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `name` varchar(100) DEFAULT NULL,
  `email` varchar(150) DEFAULT NULL,
  `password_hash` varchar(255) DEFAULT NULL,
  `role` enum('student','lecturer','admin') DEFAULT NULL,
  `institution_id` int(11) DEFAULT NULL,
  `is_active` tinyint(1) NOT NULL DEFAULT 1,
  `class_id` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `name`, `email`, `password_hash`, `role`, `institution_id`, `is_active`, `class_id`) VALUES
(2, 'AdminUser', 'admin@demo.com', '120000:l9V0Ul2r/ZlCob4LYtF1Jw==:j8RvU5jx0aBakQU0mr9UDznSRkcRG9IKaPpJtupzKEk=', 'admin', NULL, 1, NULL),
(3, 'Demo Lecturer', 'lecturer@demo.com', '120000:9rgff+hLnbSIlQSOGHSqLQ==:5HgxD7XzRSTAGlziFzIgyNlXDF6auGkQ1ltYWavECYs=', 'lecturer', 1, 1, NULL),
(4, 'John Doe', 'john@demo.com', '120000:FkpQdDCDw0QQYXtcNWKptg==:8HqDzfbJui3gStYfv6picKjYrhjFuxZ7cJ8qRA//vQU=', 'student', 1, 1, 1),
(5, 'Sarah', 'sarah@demo.com', '120000:hAH71wd9f4cV0hfIpLUBrw==:JNon3OJRjX7NLCWzHoapzOnN43/8izJri91sQlJ75nU=', 'student', 1, 1, 1),
(6, 'Mary', 'mary@demo.com', '120000:nH/nW7p7G08jvEXpd5/p7Q==:4H3JfSJKg/pV9Q9ln85Hbb4XOrLjyxM96BCf6NcdtI0=', 'student', 1, 1, 1),
(7, 'mary2', 'mary2@demo.com', '120000:9hxNYtdi7FQBRaBprgjwXQ==:jLPTltpMBUfnL3epGGrkG5OwCVhvknYTBKrYhpVDINE=', 'student', 1, 1, 1),
(8, 'Gilbert Junior', 'gilbert@demo.com', '120000:KpdhrFearTMCxx/96XZE0Q==:VP7DwaHWeswnsbzSGPTNct08FwXl84kZ+IPRrKmo7cA=', 'student', 1, 1, 1);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `assignments`
--
ALTER TABLE `assignments`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `assignment_submissions`
--
ALTER TABLE `assignment_submissions`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `classes`
--
ALTER TABLE `classes`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `uq_class` (`institution_id`,`name`);

--
-- Indexes for table `group_members`
--
ALTER TABLE `group_members`
  ADD PRIMARY KEY (`group_id`,`user_id`),
  ADD KEY `user_id` (`user_id`);

--
-- Indexes for table `institutions`
--
ALTER TABLE `institutions`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `name` (`name`);

--
-- Indexes for table `project_groups`
--
ALTER TABLE `project_groups`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `tasks`
--
ALTER TABLE `tasks`
  ADD PRIMARY KEY (`id`),
  ADD KEY `group_id` (`group_id`);

--
-- Indexes for table `task_submissions`
--
ALTER TABLE `task_submissions`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `assignments`
--
ALTER TABLE `assignments`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `assignment_submissions`
--
ALTER TABLE `assignment_submissions`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `classes`
--
ALTER TABLE `classes`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `institutions`
--
ALTER TABLE `institutions`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `project_groups`
--
ALTER TABLE `project_groups`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `tasks`
--
ALTER TABLE `tasks`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `task_submissions`
--
ALTER TABLE `task_submissions`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `group_members`
--
ALTER TABLE `group_members`
  ADD CONSTRAINT `group_members_ibfk_1` FOREIGN KEY (`group_id`) REFERENCES `project_groups` (`id`),
  ADD CONSTRAINT `group_members_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Constraints for table `tasks`
--
ALTER TABLE `tasks`
  ADD CONSTRAINT `tasks_ibfk_1` FOREIGN KEY (`group_id`) REFERENCES `project_groups` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
