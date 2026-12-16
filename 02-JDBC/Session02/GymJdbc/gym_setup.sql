
CREATE DATABASE gym_db;

USE gym_db;

DROP TABLE IF EXISTS members;

CREATE TABLE members (
    member_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(60),
    city VARCHAR(30),
    plan VARCHAR(10),
    monthly_fee DECIMAL(8,2),
    status VARCHAR(10) DEFAULT 'ACTIVE'
);

INSERT INTO members (full_name, city, plan, monthly_fee, status)
VALUES
('Rahul Patel', 'Surat', 'MONTHLY', 1000.00, 'ACTIVE'),
('Amit Shah', 'Valsad', 'QUARTERLY', 1500.00, 'ACTIVE'),
('Priya Sharma', 'Mumbai', 'ANNUAL', 2500.00, 'ACTIVE'),
('Neha Patel', 'Ahmedabad', 'MONTHLY', 800.00, 'ACTIVE'),
('Karan Mehta', 'Vadodara', 'QUARTERLY', 1800.00, 'ACTIVE'),
('Pooja Desai', 'Surat', 'ANNUAL', 2200.00, 'ACTIVE'),
('Rohit Kumar', 'Mumbai', 'MONTHLY', 1200.00, 'ACTIVE'),
('Anjali Shah', 'Valsad', 'QUARTERLY', 1600.00, 'ACTIVE'),
('Vikas Patel', 'Ahmedabad', 'ANNUAL', 2500.00, 'ACTIVE'),
('Sneha Joshi', 'Vadodara', 'MONTHLY', 900.00, 'ACTIVE');

SELECT * FROM members;
