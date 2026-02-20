# Product API – Spring Boot Assignment

Overview

This project is a RESTful Product Management API built using Java 17 and Spring Boot.  
It supports full CRUD operations, JWT-based authentication with refresh token rotation, role-based authorization, pagination, validation, and Docker support.

Tech Stack

- Java 17
- Spring Boot 3.4.2
- Spring Data JPA (Hibernate)
- Spring Security (JWT + Refresh Token Rotation)
- H2 In-Memory Database
- Swagger
- JUnit 5 & Mockito
- Docker & Docker Compose

The project follows layered architecture:

- Controller Layer – REST endpoints
- Service Layer – Business logic
- Repository Layer – Data access (Spring Data JPA)
- Security Layer – JWT authentication & authorization
- Exception Handling – Global exception handler

Authentication & Security

- JWT Access Token
- Refresh Token with rotation
- Role-based authorization (ROLE_ADMIN, ROLE_USER)
- Stateless session management
- Secure endpoints under /api/v1/**

Authentication Flow

1. Register user  
   `POST /api/v1/auth/register`

2. Login  
   `POST /api/v1/auth/login`

3. Use Access Token in header:

Authorization: Bearer <access_token>

4. Refresh token:
   `POST /api/v1/auth/refresh`

 API Endpoints

Product APIs

GET /api/v1/products
GET /api/v1/products/{id}
POST /api/v1/products
PUT /api/v1/products/{id}
DELETE /api/v1/products/{id}
GET /api/v1/products/{id}/items

GET /api/v1/products?page=0&size=5

Database

H2 In-Memory Database is used.

Access H2 Console:


http://localhost:8080/h2-console


JDBC URL:

jdbc:h2:mem:productdb
