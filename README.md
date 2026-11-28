Employee Management System

A RESTful Employee Management System developed using Java, Spring Boot, Spring Data JPA, PostgreSQL and Spring Security.

Project Overview

This project provides REST APIs to manage employee information. It supports employee CRUD operations, searching, pagination, sorting, user authentication and role-based authorization.

Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Spring Security
- Maven
- JUnit 5
- Mockito
- MockMvc
- Swagger / OpenAPI
- Git and GitHub

Features

- Create, retrieve, update and delete employee records.
- Search employees by name, department and email.
- Pagination and sorting.
- DTO-based request handling.
- Input validation using Jakarta Validation.
- Global exception handling.
- User registration and password encryption using BCrypt.
- Role-based authorization with ADMIN and USER roles.
- Unit testing using JUnit and Mockito.
- Controller testing using MockMvc.
- API documentation using Swagger UI.

API Endpoints

Employee APIs

Method| Endpoint| Description
POST| "/api/employees"| Create employee
GET| "/api/employees"| Get all employees
GET| "/api/employees/{id}"| Get employee by ID
PUT| "/api/employees/{id}"| Update employee
DELETE| "/api/employees/{id}"| Delete employee

Search APIs

Method| Endpoint| Description
GET| "/api/employees/search/name/{firstName}"| Search by name
GET| "/api/employees/search/department/{department}"| Search by department
GET| "/api/employees/search/email/{email}"| Search by email

Pagination and Sorting

- "/api/employees/pagination?page=0&size=5"
- "/api/employees/sort?sortBy=salary&direction=asc"

Authentication API

Method| Endpoint| Description
POST| "/api/auth/register"| Register a new user

Role-Based Authorization

Operation| USER| ADMIN
View employees| Allowed| Allowed
Create employee| Denied| Allowed
Update employee| Denied| Allowed
Delete employee| Denied| Allowed

Database Configuration

This project uses PostgreSQL as its database.

Configure your database connection in "application.properties".

Add your own database URL, username and password. Do not commit actual passwords or other sensitive credentials to GitHub.

How to Run the Project

1. Clone the repository.
2. Open the project in Eclipse or another Java IDE.
3. Configure PostgreSQL.
4. Update database connection properties.
5. Install the Maven dependencies.
6. Run "EmployeeManagementSystemApplication.java".
7. Test the APIs using Postman or Swagger UI.

Swagger API Documentation

After starting the application, open:

"http://localhost:8080/swagger-ui/index.html"

Testing

The project includes:

- Service layer unit tests using JUnit 5 and Mockito.
- Controller tests using MockMvc.
- Spring Security authorization tests.

GitHub Repository

"Employee Management System" (https://github.com/krudra051-web/Employee-Management-System)

---

Developed as a Java Full Stack learning project.
