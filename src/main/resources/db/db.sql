CREATE DATABASE student_db;
USE student_db;

CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    phone VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    address VARCHAR(255) NOT NULL
);

INSERT INTO students (name, phone, email, address) VALUES ('John Doe', '1234567890', 'john.doe@example.com', '123 Main St, Anytown, USA');
INSERT INTO students (name, phone, email, address) VALUES ('John Doe 2', '1234567890', 'john.doe@example.com', '123 Main St, Anytown, USA');
INSERT INTO students (name, phone, email, address) VALUES ('John Doe 3 ', '1234567890', 'john.doe@example.com', '123 Main St, Anytown, USA');
INSERT INTO students (name, phone, email, address) VALUES ('John Doe 4', '1234567890', 'john.doe@example.com', '123 Main St, Anytown, USA');

