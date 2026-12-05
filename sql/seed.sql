USE StudentManagement;

INSERT INTO Departments (DepartmentID, DepartmentName) VALUES
(1, 'Computer Science'),
(2, 'Mathematics'),
(3, 'Physics'),
(4, 'Chemistry'),
(5, 'Biology'),
(6, 'English'),
(7, 'History'),
(8, 'Economics'),
(9, 'Psychology'),
(10, 'Sociology'),
(11, 'Business Administration'),
(12, 'Electrical Engineering'),
(13, 'Mechanical Engineering'),
(14, 'Art and Design'),
(15, 'Music');

INSERT INTO Students (StudentID, FirstName, LastName, Email, Phone) VALUES
(1, 'Ava', 'Chen', 'ava.chen@example.com', '555-0101'),
(2, 'Liam', 'Patel', 'liam.patel@example.com', '555-0102'),
(3, 'Sofia', 'Ramirez', 'sofia.ramirez@example.com', '555-0103'),
(4, 'Noah', 'Johnson', 'noah.johnson@example.com', '555-0104'),
(5, 'Mia', 'Thompson', 'mia.thompson@example.com', '555-0105'),
(6, 'Ethan', 'Nguyen', 'ethan.nguyen@example.com', '555-0106'),
(7, 'Isabella', 'Garcia', 'isabella.garcia@example.com', '555-0107'),
(8, 'Lucas', 'Kim', 'lucas.kim@example.com', '555-0108'),
(9, 'Amelia', 'Brown', 'amelia.brown@example.com', '555-0109'),
(10, 'Mason', 'Davis', 'mason.davis@example.com', '555-0110'),
(11, 'Harper', 'Wilson', 'harper.wilson@example.com', '555-0111'),
(12, 'Benjamin', 'Lee', 'benjamin.lee@example.com', '555-0112'),
(13, 'Evelyn', 'Martinez', 'evelyn.martinez@example.com', '555-0113'),
(14, 'James', 'Anderson', 'james.anderson@example.com', '555-0114'),
(15, 'Charlotte', 'Taylor', 'charlotte.taylor@example.com', '555-0115'),
(16, 'Daniel', 'Thomas', 'daniel.thomas@example.com', '555-0116'),
(17, 'Grace', 'Clark', 'grace.clark@example.com', '555-0117'),
(18, 'Oliver', 'Lewis', 'oliver.lewis@example.com', '555-0118');

INSERT INTO Instructors (InstructorID, FirstName, LastName, Email, DepartmentID) VALUES
(1, 'Maya', 'Brooks', 'maya.brooks@example.com', 1),
(2, 'Aaron', 'Foster', 'aaron.foster@example.com', 2),
(3, 'Priya', 'Shah', 'priya.shah@example.com', 3),
(4, 'Henry', 'Adams', 'henry.adams@example.com', 4),
(5, 'Nina', 'Turner', 'nina.turner@example.com', 5),
(6, 'Samuel', 'Hill', 'samuel.hill@example.com', 6),
(7, 'Olivia', 'Mitchell', 'olivia.mitchell@example.com', 7),
(8, 'David', 'Carter', 'david.carter@example.com', 8),
(9, 'Zoe', 'Phillips', 'zoe.phillips@example.com', 9),
(10, 'Marcus', 'Parker', 'marcus.parker@example.com', 10),
(11, 'Elena', 'Collins', 'elena.collins@example.com', 11),
(12, 'Victor', 'Edwards', 'victor.edwards@example.com', 12),
(13, 'Rachel', 'Stewart', 'rachel.stewart@example.com', 13),
(14, 'Isaac', 'Morris', 'isaac.morris@example.com', 14),
(15, 'Lily', 'Rogers', 'lily.rogers@example.com', 15);

INSERT INTO Courses (CourseID, CourseCode, CourseName, Credits, DepartmentID,
InstructorID, Capacity, IsOpen) VALUES
(1, 'CS101', 'Introduction to Programming', 3, 1, 1, 30, TRUE),
(2, 'MATH101', 'College Algebra', 3, 2, 2, 30, TRUE),
(3, 'PHYS101', 'General Physics I', 4, 3, 3, 30, TRUE),
(4, 'CHEM101', 'General Chemistry I', 4, 4, 4, 30, TRUE),
(5, 'BIO101', 'Foundations of Biology', 3, 5, 5, 30, TRUE),
(6, 'ENG101', 'Academic Writing', 3, 6, 6, 30, TRUE),
(7, 'HIST101', 'World History', 3, 7, 7, 30, TRUE),
(8, 'ECON101', 'Principles of Economics', 3, 8, 8, 30, TRUE),
(9, 'PSY101', 'Introduction to Psychology', 3, 9, 9, 30, TRUE),
(10, 'SOC101', 'Introduction to Sociology', 3, 10, 10, 30, TRUE),
(11, 'BUS101', 'Introduction to Business', 3, 11, 11, 30, TRUE),
(12, 'EE101', 'Circuits and Electronics', 4, 12, 12, 30, TRUE),
(13, 'ME101', 'Engineering Mechanics', 4, 13, 13, 30, TRUE),
(14, 'ART101', 'Two-Dimensional Design', 3, 14, 14, 30, TRUE),
(15, 'MUS101', 'Music Fundamentals', 3, 15, 15, 30, TRUE);

INSERT INTO Enrollments
    (EnrollmentID, StudentID, CourseID, Term, EnrollmentDate) VALUES
(1, 1, 1, 'Fall 2025', '2025-08-18'),
(2, 1, 2, 'Spring 2026', '2026-01-12'),
(3, 2, 2, 'Fall 2025', '2025-08-18'),
(4, 2, 3, 'Spring 2026', '2026-01-12'),
(5, 3, 3, 'Fall 2025', '2025-08-18'),
(6, 3, 4, 'Spring 2026', '2026-01-12'),
(7, 4, 4, 'Fall 2025', '2025-08-18'),
(8, 4, 5, 'Spring 2026', '2026-01-12'),
(9, 5, 5, 'Fall 2025', '2025-08-18'),
(10, 5, 6, 'Spring 2026', '2026-01-12'),
(11, 6, 6, 'Fall 2025', '2025-08-18'),
(12, 6, 7, 'Spring 2026', '2026-01-12'),
(13, 7, 7, 'Fall 2025', '2025-08-18'),
(14, 7, 8, 'Spring 2026', '2026-01-12'),
(15, 8, 8, 'Fall 2025', '2025-08-18'),
(16, 8, 9, 'Spring 2026', '2026-01-12'),
(17, 9, 9, 'Fall 2025', '2025-08-18'),
(18, 9, 10, 'Spring 2026', '2026-01-12'),
(19, 10, 10, 'Fall 2025', '2025-08-18'),
(20, 10, 11, 'Spring 2026', '2026-01-12'),
(21, 11, 11, 'Fall 2025', '2025-08-18'),
(22, 11, 12, 'Spring 2026', '2026-01-12'),
(23, 12, 12, 'Fall 2025', '2025-08-18'),
(24, 12, 13, 'Spring 2026', '2026-01-12'),
(25, 13, 13, 'Fall 2025', '2025-08-18'),
(26, 13, 14, 'Spring 2026', '2026-01-12'),
(27, 14, 14, 'Fall 2025', '2025-08-18'),
(28, 14, 15, 'Spring 2026', '2026-01-12'),
(29, 15, 15, 'Fall 2025', '2025-08-18'),
(30, 15, 1, 'Spring 2026', '2026-01-12'),
(31, 16, 1, 'Fall 2025', '2025-08-18'),
(32, 16, 2, 'Spring 2026', '2026-01-12'),
(33, 17, 2, 'Fall 2025', '2025-08-18'),
(34, 17, 3, 'Spring 2026', '2026-01-12'),
(35, 18, 3, 'Fall 2025', '2025-08-18'),
(36, 18, 4, 'Spring 2026', '2026-01-12');


INSERT INTO Grades
    (GradeID, EnrollmentID, Percentage, LastUpdated) VALUES
(1, 1, 96.50, '2025-12-15 10:00:00'),
(2, 2, 88.00, '2026-05-20 11:15:00'),
(3, 3, 91.50, '2025-12-15 10:05:00'),
(4, 4, 84.00, '2026-05-20 11:20:00'),
(5, 5, 78.50, '2025-12-15 10:10:00'),
(6, 6, 93.00, '2026-05-20 11:25:00'),
(7, 7, 86.00, '2025-12-15 10:15:00'),
(8, 8, 89.50, '2026-05-20 11:30:00'),
(9, 9, 74.00, '2025-12-15 10:20:00'),
(10, 10, 97.50, '2026-05-20 11:35:00'),
(11, 11, 82.00, '2025-12-15 10:25:00'),
(12, 12, 68.50, '2026-05-20 11:40:00'),
(13, 13, 90.00, '2025-12-15 10:30:00'),
(14, 14, 87.00, '2026-05-20 11:45:00'),
(15, 15, 63.50, '2025-12-15 10:35:00'),
(16, 16, 95.00, '2026-05-20 11:50:00'),
(17, 17, 79.00, '2025-12-15 10:40:00'),
(18, 18, 72.50, '2026-05-20 11:55:00'),
(19, 19, 85.50, '2025-12-15 10:45:00'),
(20, 20, 92.00, '2026-05-20 12:00:00'),
(21, 21, 98.00, '2025-12-15 10:50:00'),
(22, 22, 81.50, '2026-05-20 12:05:00'),
(23, 23, 76.00, '2025-12-15 10:55:00'),
(24, 24, 66.00, '2026-05-20 12:10:00'),
(25, 25, 89.00, '2025-12-15 11:00:00'),
(26, 26, 94.50, '2026-05-20 12:15:00'),
(27, 27, 70.00, '2025-12-15 11:05:00'),
(28, 28, 83.50, '2026-05-20 12:20:00'),
(29, 29, 59.00, '2025-12-15 11:10:00'),
(30, 30, 100.00, '2026-05-20 12:25:00');

SELECT 'Departments' AS TableName, COUNT(*) AS RowCount FROM Departments
UNION ALL
SELECT 'Students', COUNT(*) FROM Students
UNION ALL
SELECT 'Instructors', COUNT(*) FROM Instructors
UNION ALL
SELECT 'Courses', COUNT(*) FROM Courses
UNION ALL
SELECT 'Enrollments', COUNT(*) FROM Enrollments
UNION ALL
SELECT 'Grades', COUNT(*) FROM Grades;
