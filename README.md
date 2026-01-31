# AuthService

Spring Boot microservice for authentication using Spring Security, JWT, BCrypt, and MySQL.

## Features
- User registration (`/auth/register`)
- User login (`/auth/login`)
- JWT token generation and validation
- Password hashing with BCrypt
- MySQL database integration

## Tech Stack
- Spring Boot
- Spring Security
- JWT (io.jsonwebtoken)
- BCrypt
- MySQL

## JWT Flow
1. User logs in → JWT generated
2. JWT sent in Authorization header
3. Gateway validates token
4. Request forwarded to other services

## Configuration
Edit `src/main/resources/application.properties` for database and JWT settings.

## Getting Started
1. Configure MySQL and update credentials in `application.properties`.
2. Build and run the application:
   ```shell
   mvn spring-boot:run
   ```
3. Use `/auth/register` and `/auth/login` endpoints.

## Endpoints
- `POST /auth/register` - Register a new user
- `POST /auth/login` - Authenticate user and receive JWT

---
Replace placeholder values (e.g., DB password, JWT secret) before production use.
