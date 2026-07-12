# Student Course Registration System

[![Live Demo](https://img.shields.io/badge/Live%20Demo-Render-blue?style=for-the-badge&logo=render)](https://student-course-registration-system-6apj.onrender.com)
[![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java)](https://www.java.com)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.0-brightgreen?style=for-the-badge&logo=springboot)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql)](https://www.mysql.com)

---

## 🌐 Live Demo

**[https://student-course-registration-system-6apj.onrender.com](https://student-course-registration-system-6apj.onrender.com)**

> **Note:** The app is hosted on Render's free tier and may take **30–60 seconds to wake up** on the first request if it has been inactive.

---

## 📖 Overview

A full-stack web-based Student Course Registration System built with **Spring Boot**, **JDBC Template**, and **MySQL**. The system supports two user roles:

- **Admin**: Manages students, courses, and enrollments.
- **Student**: Views available courses, registers, and drops them via a self-service portal.

---

## 🚀 Features

### 👨‍💼 Admin Features
- Add / View / Update / Delete Students
- Add / View / Update / Delete Courses
- View and Manage All Enrollments

### 🎓 Student Features
- Secure Login / Logout
- View Available Courses with seat count
- Register for Courses
- View Registered Courses
- Drop Courses

### 🔒 Business Rules
- Prevent duplicate enrollments
- Prevent registration when no seats are available
- Automatically update seat counts on enroll/drop
- Foreign key validation for data integrity
- BCrypt password hashing for all user accounts

---

## 🛠️ Technologies Used

| Layer | Technology |
|---|---|
| Backend | Java 21, Spring Boot 4.1.0 |
| Database Access | Spring JDBC Template |
| Database | MySQL 8.0 |
| Frontend | HTML5, CSS3, JavaScript, Bootstrap |
| Security | Spring Security Crypto (BCrypt) |
| Deployment | Docker, Render, Clever Cloud MySQL |

---

## 🗂️ Project Structure

```
src/
├── main/
│   ├── java/com/projects/StudentCourseRegistration/
│   │   ├── controller/       # REST Controllers
│   │   ├── service/          # Business Logic Layer
│   │   ├── repository/       # JDBC Data Access Layer
│   │   ├── model/            # Domain Models (POJO)
│   │   ├── exception/        # Custom Exceptions & Global Handler
│   │   └── security/         # Security Utilities
│   └── resources/
│       ├── static/           # HTML, CSS, JS Frontend
│       ├── schema.sql        # Database Schema (auto-runs on startup)
│       ├── data.sql          # Seed Data (auto-runs on startup)
│       └── application.properties
├── Dockerfile                # Multi-stage Docker build
└── student_course_registration.sql  # Standalone DB setup script
```

---

## 💻 Running Locally

### Prerequisites
- Java 21+
- MySQL 8.0+
- Maven (or use the included `mvnw` wrapper)

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/GitTarun1/Student-Course-Registration-System_TNAZINGOC.git
   cd Student-Course-Registration-System_TNAZINGOC
   ```

2. **Set up the database**
   - Create a MySQL database:
     ```sql
     CREATE DATABASE student_course_db;
     ```
   - (Optional) Run the standalone SQL script to set up tables and seed data:
     ```sql
     source student_course_registration.sql;
     ```

3. **Configure environment variables** (or update `application.properties`):
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/student_course_db
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

4. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

5. **Open in browser**
   ```
   http://localhost:8080/login.html
   ```

---

## 🐳 Running with Docker

```bash
docker build -t student-course-registration .
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://your-host:3306/your-db \
  -e SPRING_DATASOURCE_USERNAME=your-user \
  -e SPRING_DATASOURCE_PASSWORD=your-password \
  student-course-registration
```

---

## 🔑 Sample Login Credentials

### Admin
| Username | Password |
|---|---|
| `admin` | `admin123` |

### Students
| Username | Password |
|---|---|
| `tarun` | `1234` |
| `akhil` | `1234` |
| `shannu` | `1234` |
| `mouli` | `1234` |
| `subbu` | `1234` |

---

## 🔮 Future Improvements

- Full Spring Security integration with session management
- Search and filter functionality for courses and students
- Admin analytics dashboard
- Email notifications on enrollment confirmation
- Pagination for large datasets

---

## 👤 Author

**Tarun Kumar Chintalapudi**

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).