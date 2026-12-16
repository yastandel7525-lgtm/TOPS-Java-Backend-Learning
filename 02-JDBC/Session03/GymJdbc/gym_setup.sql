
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

INSERT INTO members (full_name, city, plan, monthly_fee) VALUES
('Rahul Patel', 'Surat', 'MONTHLY', 1000),
('Amit Shah', 'Valsad', 'QUARTERLY', 1500),
('Priya Sharma', 'Mumbai', 'ANNUAL', 2500),
('Neha Patel', 'Ahmedabad', 'MONTHLY', 800),
('Jay Shah', 'Vadodara', 'QUARTERLY', 1800),
('Ravi Kumar', 'Delhi', 'ANNUAL', 2200),
('Pooja Desai', 'Surat', 'MONTHLY', 1200),
('Karan Mehta', 'Mumbai', 'QUARTERLY', 2000),
('Riya Joshi', 'Valsad', 'ANNUAL', 2400),
('Amit Kumar', 'Ahmedabad', 'MONTHLY', 900);

SELECT * FROM members;
