CREATE DATABASE isimm_lab2;
\c isimm_lab2

CREATE TABLE students (
    id SERIAL PRIMARY KEY,
    name VARCHAR(60) NOT NULL,
    section VARCHAR(20) NOT NULL,
    grade DOUBLE PRECISION NOT NULL
);

INSERT INTO students (name, section, grade) VALUES
    ('Ali', 'GL', 15.5),
    ('Sarra', 'GL', 12.0),
    ('Youssef', 'RT', 14.0),
    ('Meriem', 'RT', 17.0);

SELECT COUNT(*) AS total FROM students;
SELECT * FROM students;
