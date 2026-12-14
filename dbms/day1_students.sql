CREATE TABLE students (
    student_id INT PRIMARY KEY,
    name VARCHAR(50),
    branch VARCHAR(30),
    marks INT
);

INSERT INTO students VALUES
(101, 'Rahul', 'CSE', 85),
(102, 'Arjun', 'CSE', 90),
(103, 'Priya', 'AIML', 92);

SELECT * FROM students;
SELECT name, marks FROM students WHERE marks > 85;