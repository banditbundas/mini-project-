-- Database Schema for Online Student Management System
-- This script creates the database and tables

-- Create database (if not exists)
CREATE DATABASE IF NOT EXISTS student_management;
USE student_management;

-- Drop tables if they exist (for clean setup)
DROP TABLE IF EXISTS payments;
DROP TABLE IF EXISTS students;
DROP TABLE IF EXISTS courses;

-- Create courses table
CREATE TABLE courses (
    course_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    duration INT NOT NULL
);

-- Create students table
CREATE TABLE students (
    student_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    course_id BIGINT,
    balance DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE SET NULL
);

-- Create payments table
CREATE TABLE payments (
    payment_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    payment_date DATETIME NOT NULL,
    payment_type VARCHAR(20) NOT NULL,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE
);

-- Create indexes for better performance
CREATE INDEX idx_student_course ON students(course_id);
CREATE INDEX idx_payment_student ON payments(student_id);
CREATE INDEX idx_payment_date ON payments(payment_date);

-- Insert sample data (optional)
INSERT INTO courses (course_name, duration) VALUES
('Java Programming', 6),
('Spring Framework', 3),
('Hibernate ORM', 2);

INSERT INTO students (name, course_id, balance) VALUES
('John Doe', 1, 5000.00),
('Jane Smith', 2, 3000.00),
('Bob Johnson', NULL, 2000.00);

