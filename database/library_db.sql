CREATE DATABASE library_db;
use library_db;
CREATE TABLE books(
    book_id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100),
    author VARCHAR(100),
    category VARCHAR(50),
    price DOUBLE,
    quantity INT
);
CREATE TABLE students(
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    department VARCHAR(50),
    phone VARCHAR(15)
);

CREATE TABLE issued_books(
    issue_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    book_id INT,
    issue_date DATE,
    return_date DATE,
    status VARCHAR(20),
    FOREIGN KEY(student_id) REFERENCES students(student_id),
    FOREIGN KEY(book_id) REFERENCES books(book_id)
);

CREATE TABLE admin(
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50),
    password VARCHAR(50)
);

INSERT INTO admin(username,password)
VALUES('admin','admin123');
select *from books;
select *from Students;

CREATE TABLE student_login(
    login_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    FOREIGN KEY(student_id) REFERENCES students(student_id)
);
INSERT INTO student_login(student_id,username,password)
VALUES
(2,'22IT101','it123'),
(3,'22CS102','cse123');
SELECT * FROM student_login;
select *from student_login;
