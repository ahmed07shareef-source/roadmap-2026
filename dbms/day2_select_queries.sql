SELECT name, branch FROM students;
SELECT * FROM students WHERE marks > 85;
SELECT * FROM students ORDER BY marks DESC;
SELECT * FROM students ORDER BY marks DESC LIMIT 2;
SELECT * FROM students WHERE branch = 'CSE' AND marks >= 80;

SELECT name, marks FROM students WHERE marks < 90 ORDER BY marks DESC;
SELECT * FROM students ORDER BY marks ASC LIMIT 1;
