# E-Learning System

![Java](https://img.shields.io/badge/Java-19-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-brightgreen)
![React](https://img.shields.io/badge/React-19-blue)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1)
![License](https://img.shields.io/badge/License-MIT-green)

A full-stack e-learning platform with **Spring Boot** (REST API) and **React** (SPA). Supports **Admin**, **Teacher**, and **Student** roles with JWT-based authentication.

## Features

- **Students** — Register, browse/search courses, enroll/unenroll, view lessons, track progress
- **Teachers** — Register as instructor, create/manage courses, add lessons, view enrolled students
- **Admins** — Dashboard with platform stats, manage users and courses

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Frontend | React 19, React Router 7, Axios, Vite |
| Backend | Spring Boot 3.2, Spring Security, Spring Data JPA |
| Database | MySQL 8.0 |
| Auth | JWT (HS256), BCrypt |
| Build | Maven, npm |

## Quick Start

### Prerequisites

- Java 17+, Node.js 18+, MySQL 8.0, Maven 3.8+

### 1. Database

```sql
CREATE DATABASE IF NOT EXISTS elearning_db;
```

Update credentials in `backend/src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=your_password
```

### 2. Backend

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

Runs on `http://localhost:8080`

### 3. Frontend

```bash
cd frontend
npm install
npm run dev
```

Runs on `http://localhost:5173`

## Default Credentials

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@elearning.com | admin123 |
| Teacher | ashok@elearning.com | ashok@123 |
| Student | ketan@elearning.com | ketan@123 |

## API Overview

| Endpoint | Description |
|----------|-------------|
| `POST /api/auth/register` | Register user |
| `POST /api/auth/login` | Login & get JWT |
| `GET /api/courses` | List all courses |
| `GET /api/courses/{id}` | Get course details |
| `POST /api/courses` | Create course (Teacher) |
| `POST /api/enrollments/{courseId}` | Enroll in course |
| `GET /api/enrollments/my` | My enrollments |
| `GET /api/courses/{courseId}/lessons` | Get lessons |
| `GET /api/users` | List users (Admin) |
| `DELETE /api/users/{id}` | Delete user (Admin) |

## Project Structure

```
e-learning-system/
├── backend/
│   └── src/main/java/com/elearning/
│       ├── config/        # Security, JWT, seed data
│       ├── controller/    # REST endpoints
│       ├── dto/           # Request/response objects
│       ├── model/         # JPA entities (User, Course, Lesson, Enrollment)
│       ├── repository/    # Spring Data JPA repos
│       └── service/       # Business logic
├── frontend/
│   └── src/
│       ├── api/           # Axios config
│       ├── components/    # Navbar, PrivateRoute
│       ├── context/       # AuthContext (global auth state)
│       └── pages/         # Home, Login, Register, Courses, Dashboard, etc.
└── database/
    └── schema.sql         # DDL reference
```

## License

