
# Student Management System

A web-based Student Management System developed using Java and Spring Boot. It helps administrators manage student records through a simple and user-friendly interface.

## Features

- Admin Login and Logout
- Secure authentication using Spring Security
- BCrypt password hashinggit add README.md
- Add new student records
- View all student records
- Update student information
- Delete student records
- Search students by name or student ID
- Form validation
- MySQL database integration

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application development |
| Spring Security | Authentication and security |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| MySQL | Database |
| Thymeleaf | Template engine |
| HTML & CSS | Frontend |

## Project Requirements

- Java JDK
- Maven
- MySQL Server
- IntelliJ IDEA or another Java IDE
- Web browser

## Installation and Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/VinayJavaDeveloper1/student-management.git
   ```

2. Open the project in IntelliJ IDEA.

3. Create a MySQL database:

   ```sql
   CREATE DATABASE student_db;
   ```

4. Configure your database credentials in:

   `src/main/resources/application.properties`

5. Run the Spring Boot application.

6. Open the application in your browser:

   `http://localhost:8080`

## Admin Login

The application creates a default admin account during initial startup if one does not already exist.

- Username: `admin`
- Password: `Admin@123`

**Note:** Change the default credentials before deploying the application publicly.

## Database

MySQL is used to store student and administrator information. Spring Data JPA and Hibernate manage database operations.

## Developer

**Vinay**

GitHub: [VinayJavaDeveloper1](https://github.com/VinayJavaDeveloper1)

---

*This project was developed as part of academic project work.*
