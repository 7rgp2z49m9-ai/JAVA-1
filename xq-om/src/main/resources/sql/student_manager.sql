CREATE DATABASE IF NOT EXISTS student_manager DEFAULT CHARACTER SET utf8mb4;
USE student_manager;

CREATE TABLE IF NOT EXISTS student (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_no VARCHAR(30) NOT NULL,
    name VARCHAR(30) NOT NULL,
    gender VARCHAR(10),
    age INT,
    major VARCHAR(50),
    phone VARCHAR(30)
);

INSERT INTO student(student_no, name, gender, age, major, phone)
SELECT '2024001', '张三', '男', 20, '计算机科学与技术', '13800000001'
WHERE NOT EXISTS (SELECT 1 FROM student WHERE student_no='2024001');

INSERT INTO student(student_no, name, gender, age, major, phone)
SELECT '2024002', '李四', '女', 21, '软件工程', '13800000002'
WHERE NOT EXISTS (SELECT 1 FROM student WHERE student_no='2024002');

INSERT INTO student(student_no, name, gender, age, major, phone)
SELECT '2024003', '王五', '男', 19, '信息管理', '13800000003'
WHERE NOT EXISTS (SELECT 1 FROM student WHERE student_no='2024003');
