# Employee Management System

A full-stack Employee Management System built using **Java 21, Spring Boot, Spring Data JPA, PostgreSQL, Spring Security, and React**.

## Project Overview

The Employee Management System is a web application designed to manage employee information through RESTful APIs and an interactive React frontend.

It provides employee CRUD operations, global search, pagination, dynamic sorting, dashboard statistics, authentication, and role-based authorization.

## Technologies Used

**Backend**
- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- Spring Security
- PostgreSQL
- Maven

**Frontend**
- React
- JavaScript
- HTML5
- CSS3
- Vite

**Testing and Tools**
- Postman
- Eclipse
- VS Code
- Git and GitHub

## Features

- Employee CRUD operations.
- Global employee search by first name, last name, email, and department.
- Pagination with configurable page size.
- Dynamic sorting by employee ID, first name, salary, and department.
- Ascending and descending sorting.
- Dashboard statistics:
  - Total employees
  - Total departments
  - Average salary
  - Highest salary
- DTO-based request handling.
- Input validation using Jakarta Validation.
- Global exception handling.
- User registration and password encryption using BCrypt.
- HTTP Basic authentication.
- Role-based authorization using ADMIN and USER roles.
- Responsive React frontend.


## API Endpoints

### Employee APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employee` | Create employee |
| GET | `/api/employee/all` | Get all employees |
| PUT | `/api/employee/{id}` | Update employee |
| DELETE | `/api/employee/{id}` | Delete employee |
| GET | `/api/employee/pagination` | Get paginated employees |
| GET | `/api/employee/search` | Search employees |
| GET | `/api/employee/statistics` | Get employee statistics |

### Pagination and Sorting

Example:

`/api/employee/pagination?page=0&size=5&sortBy=salary&direction=desc`

Parameters:
- `page`: Page number (starts from 0).
- `size`: Number of records per page.
- `sortBy`: Sorting field.
- `direction`: `asc` or `desc`.

### Search API

Example:

`/api/employee/search?keyword=aman&page=0&size=5&sortBy=salary&direction=desc`

Supports partial and case-insensitive searching across employee fields.

### Authentication APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a new user |
| GET | `/api/auth/me` | Get current authenticated user |

## Role-Based Authorization

| Operation | USER | ADMIN |
|---|---|---|
| View employees | Allowed | Allowed |
| Create employee | Denied | Allowed |
| Update employee | Denied | Allowed |
| Delete employee | Denied | Allowed |

## Database Configuration

This project uses PostgreSQL as its database.

Configure your database connection in `application.properties`.

Add your own database URL, username, and password.

**Important:** Never commit actual database credentials or sensitive information to GitHub.

## How to Run the Project

1. Clone the repository.
2. Open the backend project in Eclipse or another Java IDE.
3. Configure PostgreSQL.
4. Update database connection properties.
5. Install Maven dependencies.
6. Run `EmployeeManagementSystemApplication.java`.
7. Open the frontend directory in VS Code.
8. Install frontend dependencies using `npm install`.
9. Start the React application using `npm run dev`.
10. Access the frontend and test the application.



## GitHub Repository

[Employee Management System](https://github.com/krudra051-web/Employee-Management-System)

---

Developed as a Java Full Stack project.
