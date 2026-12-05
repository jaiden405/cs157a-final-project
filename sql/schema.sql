CREATE DATABASE IF NOT EXISTS StudentManagement
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE StudentManagement;

DROP VIEW IF EXISTS vw_student_academic_records;
DROP TABLE IF EXISTS Grades;
DROP TABLE IF EXISTS Enrollments;
DROP TABLE IF EXISTS Courses;
DROP TABLE IF EXISTS Instructors;
DROP TABLE IF EXISTS Students;
DROP TABLE IF EXISTS Departments;

CREATE TABLE Departments (
    DepartmentID INT NOT NULL AUTO_INCREMENT,
    DepartmentName VARCHAR(100) NOT NULL,
    CONSTRAINT pk_departments PRIMARY KEY (DepartmentID),
    CONSTRAINT uq_departments_name UNIQUE (DepartmentName)
) ENGINE = InnoDB;

CREATE TABLE Students (
    StudentID INT NOT NULL AUTO_INCREMENT,
    FirstName VARCHAR(50) NOT NULL,
    LastName VARCHAR(50) NOT NULL,
    Email VARCHAR(254) NOT NULL,
    Phone VARCHAR(20) NOT NULL,
    CONSTRAINT pk_students PRIMARY KEY (StudentID),
    CONSTRAINT uq_students_email UNIQUE (Email)
) ENGINE = InnoDB;

CREATE TABLE Instructors (
    InstructorID INT NOT NULL AUTO_INCREMENT,
    FirstName VARCHAR(50) NOT NULL,
    LastName VARCHAR(50) NOT NULL,
    Email VARCHAR(254) NOT NULL,
    DepartmentID INT NOT NULL,
    CONSTRAINT pk_instructors PRIMARY KEY (InstructorID),
    CONSTRAINT uq_instructors_email UNIQUE (Email),
    CONSTRAINT fk_instructors_department
        FOREIGN KEY (DepartmentID)
        REFERENCES Departments (DepartmentID)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE = InnoDB;

CREATE TABLE Courses (
    CourseID INT NOT NULL AUTO_INCREMENT,
    CourseCode VARCHAR(20) NOT NULL,
    CourseName VARCHAR(100) NOT NULL,
    Credits TINYINT UNSIGNED NOT NULL,
    DepartmentID INT NOT NULL,
    InstructorID INT NOT NULL,
    Capacity SMALLINT UNSIGNED NOT NULL,
    IsOpen BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT pk_courses PRIMARY KEY (CourseID),
    CONSTRAINT uq_courses_code UNIQUE (CourseCode),
    CONSTRAINT chk_courses_credits CHECK (Credits BETWEEN 1 AND 6),
    CONSTRAINT chk_courses_capacity CHECK (Capacity >= 1),
    CONSTRAINT fk_courses_department
        FOREIGN KEY (DepartmentID)
        REFERENCES Departments (DepartmentID)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_courses_instructor
        FOREIGN KEY (InstructorID)
        REFERENCES Instructors (InstructorID)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE = InnoDB;

CREATE TABLE Enrollments (
    EnrollmentID INT NOT NULL AUTO_INCREMENT,
    StudentID INT NOT NULL,
    CourseID INT NOT NULL,
    Term VARCHAR(20) NOT NULL,
    EnrollmentDate DATE NOT NULL,
    CONSTRAINT pk_enrollments PRIMARY KEY (EnrollmentID),
    CONSTRAINT uq_enrollment_student_course_term
        UNIQUE (StudentID, CourseID, Term),
    CONSTRAINT fk_enrollments_student
        FOREIGN KEY (StudentID)
        REFERENCES Students (StudentID)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_enrollments_course
        FOREIGN KEY (CourseID)
        REFERENCES Courses (CourseID)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE = InnoDB;

CREATE TABLE Grades (
    GradeID INT NOT NULL AUTO_INCREMENT,
    EnrollmentID INT NOT NULL,
    Percentage DECIMAL(5,2) NOT NULL,
    LastUpdated DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT pk_grades PRIMARY KEY (GradeID),
    CONSTRAINT uq_grades_enrollment UNIQUE (EnrollmentID),
    CONSTRAINT chk_grades_percentage CHECK (Percentage BETWEEN 0.00 AND 100.00),
    CONSTRAINT fk_grades_enrollment
        FOREIGN KEY (EnrollmentID)
        REFERENCES Enrollments (EnrollmentID)
        ON UPDATE CASCADE
        ON DELETE CASCADE
) ENGINE = InnoDB;

CREATE OR REPLACE VIEW vw_student_academic_records AS
SELECT
    s.StudentID,
    CONCAT(s.FirstName, ' ', s.LastName) AS StudentName,
    c.CourseCode,
    c.CourseName,
    e.Term,
    e.EnrollmentDate,
    CASE
        WHEN g.GradeID IS NULL THEN 'Pending'
        ELSE CONCAT(CAST(g.Percentage AS CHAR), '%')
    END AS PercentageDisplay,
    CASE
        WHEN g.GradeID IS NULL THEN 'Pending'
        WHEN g.Percentage >= 97.00 THEN 'A+'
        WHEN g.Percentage >= 93.00 THEN 'A'
        WHEN g.Percentage >= 90.00 THEN 'A-'
        WHEN g.Percentage >= 87.00 THEN 'B+'
        WHEN g.Percentage >= 83.00 THEN 'B'
        WHEN g.Percentage >= 80.00 THEN 'B-'
        WHEN g.Percentage >= 77.00 THEN 'C+'
        WHEN g.Percentage >= 73.00 THEN 'C'
        WHEN g.Percentage >= 70.00 THEN 'C-'
        WHEN g.Percentage >= 67.00 THEN 'D+'
        WHEN g.Percentage >= 63.00 THEN 'D'
        WHEN g.Percentage >= 60.00 THEN 'D-'
        ELSE 'F'
    END AS LetterGrade
FROM Students AS s
INNER JOIN Enrollments AS e
    ON e.StudentID = s.StudentID
INNER JOIN Courses AS c
    ON c.CourseID = e.CourseID
LEFT JOIN Grades AS g
    ON g.EnrollmentID = e.EnrollmentID;