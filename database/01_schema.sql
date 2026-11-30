CREATE DATABASE IF NOT EXISTS giftwise_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE giftwise_db;
CREATE TABLE IF NOT EXISTS users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('USER','ADMIN') NOT NULL DEFAULT 'USER',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status ENUM('ACTIVE','INACTIVE') NOT NULL DEFAULT 'ACTIVE'
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS gifts (
    gift_id INT AUTO_INCREMENT PRIMARY KEY,
    gift_name VARCHAR(120) NOT NULL,
    description VARCHAR(1000) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    min_age INT NOT NULL,
    max_age INT NOT NULL,
    CHECK (price >= 0 AND price <= 100000),
    CHECK (min_age >= 0 AND max_age <= 120 AND min_age <= max_age)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS interests (
    interest_id INT AUTO_INCREMENT PRIMARY KEY,
    interest_name VARCHAR(80) NOT NULL UNIQUE
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS occasions (
    occasion_id INT AUTO_INCREMENT PRIMARY KEY,
    occasion_name VARCHAR(80) NOT NULL UNIQUE
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS gift_interests (
    gift_id INT NOT NULL,
    interest_id INT NOT NULL,
    PRIMARY KEY (gift_id, interest_id),
    FOREIGN KEY (gift_id) REFERENCES gifts(gift_id) ON DELETE CASCADE,
    FOREIGN KEY (interest_id) REFERENCES interests(interest_id) ON DELETE RESTRICT
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS gift_occasions (
    gift_id INT NOT NULL,
    occasion_id INT NOT NULL,
    PRIMARY KEY (gift_id, occasion_id),
    FOREIGN KEY (gift_id) REFERENCES gifts(gift_id) ON DELETE CASCADE,
    FOREIGN KEY (occasion_id) REFERENCES occasions(occasion_id) ON DELETE RESTRICT
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS saved_gifts (
    user_id INT NOT NULL,
    gift_id INT NOT NULL,
    saved_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (user_id, gift_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (gift_id) REFERENCES gifts(gift_id) ON DELETE CASCADE
) ENGINE=InnoDB;
