# DBMS Notes

## Day 1 (Dec 14)

### Database vs DBMS
- **Database:** an organised collection of data.
- **DBMS:** software used to create, retrieve, update and manage that data (PostgreSQL, MySQL, Oracle, SQL Server).

### Table basics
- **Table:** a collection of related data.
- **Row (record):** one complete entry.
- **Column (attribute):** one property of the data.
- Example: 500 records and 5 attributes means 500 rows and 5 columns.

### Keys
- **Primary key:** uniquely identifies each row. It must be unique and cannot be NULL.
- **Foreign key:** a column that references a key in another table, so the tables are related and data stays consistent (referential integrity).
- Example: `Fees.student_id` references `Students.student_id`.

### Practical
- Created `roadmap_db` in PostgreSQL (pgAdmin), made a `students` table, inserted 3 rows, and ran SELECT with WHERE.
- Code: `day1_students.sql`

### Interview one-liners
- Database = the data. DBMS = the software that manages it.
- Primary key = unique and not NULL. Foreign key = link to another table's key.

## Day 2 (Dec 16): SELECT, WHERE, ORDER BY, LIMIT

### SELECT
- Retrieves data from a table.
- `SELECT * FROM students;` returns all columns.
- `SELECT name, marks FROM students;` returns only the listed columns.

### WHERE
- Filters rows based on a condition.
- Operators: `=`, `>`, `<`, `>=`, `<=`, `<>` (not equal).
- Combine conditions with `AND` and `OR`.
- Example: `SELECT * FROM students WHERE branch = 'CSE' AND marks >= 80;`

### ORDER BY
- Sorts the result. `ASC` is lowest to highest (default). `DESC` is highest to lowest.
- Example: `SELECT * FROM students ORDER BY marks DESC;`

### LIMIT
- Restricts how many rows are returned.
- Example: `SELECT * FROM students ORDER BY marks DESC LIMIT 2;` gives the top two by marks.

### Clause order
- `SELECT ... FROM ... WHERE ... ORDER BY ... LIMIT ...`
- Example with everything: `SELECT name, marks FROM students WHERE marks >= 80 ORDER BY marks DESC LIMIT 2;`

### Practical
- Wrote 5 queries plus a 2-query retest on the `students` table.
- Code: `day2_select_queries.sql`

### Quick patterns
- Lowest value: `ORDER BY marks ASC LIMIT 1`
- Highest value: `ORDER BY marks DESC LIMIT 1`
- Top N: `ORDER BY column DESC LIMIT N`

### Mistakes and learning
- Wrote `LIMIT BY 2`. The correct syntax is `LIMIT 2` (there is no BY).
- Keep a space around keywords (`'CSE' AND marks`) for readability.