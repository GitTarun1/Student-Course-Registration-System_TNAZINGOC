-- Seed default students
INSERT IGNORE INTO students(id, first_name, last_name, email, phone)
VALUES
    (1, 'Tarun', 'Kumar', 'tarun@example.com', '1234567890'),
    (2, 'Akhil', 'Sharma', 'akhil@example.com', '1234567891'),
    (3, 'Shannu', 'Reddy', 'shannu@example.com', '1234567892'),
    (4, 'Mouli', 'Krishna', 'mouli@example.com', '1234567893'),
    (5, 'Subbu', 'Rao', 'subbu@example.com', '1234567894');

-- Seed default users with BCrypt hashed passwords
-- Passwords: admin -> admin123, students -> 1234
-- Using REPLACE INTO to always enforce correct BCrypt hashes (works like DELETE+INSERT on duplicate PK)
REPLACE INTO users(id, username, password, `role`, student_id)
VALUES
    (1, 'admin', '$2a$10$iNvFYiZ4WO0YaCdNak7HNO6sZFzdkjAK0q.t1fdLMWV3OQK73phnq', 'ADMIN', NULL),
    (2, 'tarun', '$2a$10$TOLh/R89FvoUUi2v/XSMS.2XRyjY.GLLA3.rHfaV4lln9ouAfl/kO', 'STUDENT', 1),
    (3, 'akhil', '$2a$10$TOLh/R89FvoUUi2v/XSMS.2XRyjY.GLLA3.rHfaV4lln9ouAfl/kO', 'STUDENT', 2),
    (4, 'shannu', '$2a$10$TOLh/R89FvoUUi2v/XSMS.2XRyjY.GLLA3.rHfaV4lln9ouAfl/kO', 'STUDENT', 3),
    (5, 'mouli', '$2a$10$TOLh/R89FvoUUi2v/XSMS.2XRyjY.GLLA3.rHfaV4lln9ouAfl/kO', 'STUDENT', 4),
    (6, 'subbu', '$2a$10$TOLh/R89FvoUUi2v/XSMS.2XRyjY.GLLA3.rHfaV4lln9ouAfl/kO', 'STUDENT', 5);

-- Seed default courses
INSERT IGNORE INTO courses(id, course_name, course_code, credits, available_seats)
VALUES
    (1, 'Introduction to Computer Science', 'CS101', 4, 30),
    (2, 'Data Structures & Algorithms', 'CS201', 4, 25),
    (3, 'Database Management Systems', 'CS301', 3, 28),
    (4, 'Web Development', 'CS401', 3, 20),
    (5, 'Software Engineering', 'CS402', 4, 15);
