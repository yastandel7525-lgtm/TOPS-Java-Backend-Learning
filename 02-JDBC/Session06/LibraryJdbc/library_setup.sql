CREATE DATABASE IF NOT EXISTS library_db;

USE library_db;

DROP TABLE IF EXISTS books;

CREATE TABLE books (
    book_id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(80),
    author VARCHAR(50),
    category VARCHAR(30),
    copies_available INT
);

INSERT INTO books (title, author, category, copies_available) VALUES
('The Hidden Universe', 'Rohan Mehta', 'Science', 5),
('Journey Through Space', 'Anita Shah', 'Science', 3),
('Secrets of the Human Brain', 'Karan Patel', 'Science', 0),
('The Lost Kingdom', 'Priya Desai', 'Fiction', 4),
('Mystery of the Old House', 'Amit Shah', 'Fiction', 2),
('Wings of Tomorrow', 'Neha Patel', 'Fiction', 1),
('Stories of Ancient India', 'Raj Mehta', 'History', 5),
('The Forgotten Empire', 'Pooja Shah', 'History', 0),
('Whispers of the Heart', 'Riya Desai', 'Poetry', 3),
('Dreams in the Rain', 'Vikas Patel', 'Poetry', 2);

SELECT * FROM books;