
CREATE DATABASE IF NOT EXISTS pg_db;

USE pg_db;

DROP TABLE IF EXISTS residents;
DROP TABLE IF EXISTS rooms;

CREATE TABLE rooms (
    room_no VARCHAR(5) PRIMARY KEY,
    capacity INT,
    occupied INT DEFAULT 0,
    monthly_rent DECIMAL(8,2)
);

CREATE TABLE residents (
    resident_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(60),
    home_city VARCHAR(30),
    room_no VARCHAR(5)
);

DESCRIBE rooms;

DESCRIBE residents;
