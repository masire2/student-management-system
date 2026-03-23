CREATE DATABASE IF NOT EXISTS student_management;
USE student_management;

CREATE TABLE IF NOT EXISTS students (
    reg_no VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    programme VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS lecturers (
    staff_id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS courses (
    course_code VARCHAR(10) PRIMARY KEY,
    title VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS student_courses (
    reg_no VARCHAR(20),
    course_code VARCHAR(10),
    PRIMARY KEY (reg_no, course_code),
    FOREIGN KEY (reg_no) REFERENCES students(reg_no) ON DELETE CASCADE,
    FOREIGN KEY (course_code) REFERENCES courses(course_code) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS lecturer_courses (
    staff_id VARCHAR(20),
    course_code VARCHAR(10),
    PRIMARY KEY (staff_id, course_code),
    FOREIGN KEY (staff_id) REFERENCES lecturers(staff_id) ON DELETE CASCADE,
    FOREIGN KEY (course_code) REFERENCES courses(course_code) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS scores (
    reg_no VARCHAR(20),
    course_code VARCHAR(10),
    cat_score DOUBLE DEFAULT 0,
    exam_score DOUBLE DEFAULT 0,
    PRIMARY KEY (reg_no, course_code),
    FOREIGN KEY (reg_no) REFERENCES students(reg_no) ON DELETE CASCADE,
    FOREIGN KEY (course_code) REFERENCES courses(course_code) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS books (
    isbn VARCHAR(20) PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    edition VARCHAR(50),
    version VARCHAR(50),
    year_published INT,
    total_copies INT DEFAULT 0,
    available_copies INT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS borrowed_books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    isbn VARCHAR(20),
    reg_no VARCHAR(20),
    date_borrowed DATE,
    due_date DATE,
    is_returned BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (isbn) REFERENCES books(isbn) ON DELETE CASCADE,
    FOREIGN KEY (reg_no) REFERENCES students(reg_no) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS reservations (
    id INT AUTO_INCREMENT PRIMARY KEY,
    isbn VARCHAR(20),
    reg_no VARCHAR(20),
    date_reserved DATE,
    FOREIGN KEY (isbn) REFERENCES books(isbn) ON DELETE CASCADE,
    FOREIGN KEY (reg_no) REFERENCES students(reg_no) ON DELETE CASCADE
);
