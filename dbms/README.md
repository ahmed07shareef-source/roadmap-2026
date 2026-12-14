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
