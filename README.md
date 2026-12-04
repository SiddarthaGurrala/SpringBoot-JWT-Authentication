# Spring Boot JWT Authentication

A secure REST API built using **Spring Boot, Spring Security, JWT, MySQL, and BCrypt** that provides user registration, login, and token-based authentication for protected endpoints.

## Features

- User Registration (Signup)
- User Login with username and password
- Password encryption using BCrypt
- JWT Token generation after successful login
- JWT Authentication Filter (Middleware)
- Protected Profile API
- Token validation and expiration
- Unauthorized access protection
- MySQL database integration
- RESTful API architecture

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Web | REST API Development |
| Spring Security | Authentication and Authorization |
| Spring Data JPA | Database Operations |
| MySQL | Database |
| BCrypt | Password Hashing |
| JWT | Token-Based Authentication |
| Maven | Dependency Management |
| Postman | API Testing |

## Project Structure

```text
userauth/
├── src/
│   └── main/
│       ├── java/com/example/userauth/
│       │   ├── config/
│       │   │   └── SecurityConfig.java
│       │   ├── controller/
│       │   │   └── UserController.java
│       │   ├── dto/
│       │   │   ├── SignupRequest.java
│       │   │   └── LoginRequest.java
│       │   ├── entity/
│       │   │   └── User.java
│       │   ├── filter/
│       │   │   └── JwtAuthenticationFilter.java
│       │   ├── repository/
│       │   │   └── UserRepository.java
│       │   ├── service/
│       │   │   ├── UserService.java
│       │   │   ├── JwtService.java
│       │   │   └── PasswordConfig.java
│       │   └── UserauthApplication.java
│       └── resources/
│           └── application.properties
├── pom.xml
└── README.md
```

## Authentication Flow

1. User registers with a username and password.
2. The password is hashed using BCrypt before storing it in MySQL.
3. User logs in with their credentials.
4. The server verifies the username and password.
5. A JWT token is generated after successful authentication.
6. The client sends the JWT token with requests to protected APIs.
7. The JWT Authentication Filter validates the token.
8. Spring Security allows authenticated requests to access protected endpoints.

## API Endpoints

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/api/users/signup` | Register a new user | Public |
| POST | `/api/users/login` | Login and generate JWT | Public |
| GET | `/api/users/profile` | Access user profile | Authenticated |

## API Usage

### 1. Signup

**Request**

```http
POST http://localhost:8080/api/users/signup
```

**JSON Body**

```json
{
  "username": "siddu123",
  "password": "Siddu@123"
}
```

**Expected Response**

```json
{
  "message": "User registered successfully"
}
```

### 2. Login

**Request**

```http
POST http://localhost:8080/api/users/login
```

**JSON Body**

```json
{
  "username": "siddu123",
  "password": "Siddu@123"
}
```

**Expected Response**

```json
{
  "message": "Login successful",
  "token": "<JWT_TOKEN>"
}
```

### 3. Access Protected Profile

**Request**

```http
GET http://localhost:8080/api/users/profile
```

**Authorization**

```http
Authorization: Bearer <JWT_TOKEN>
```

**Expected Response**

```json
{
  "message": "Welcome to your profile",
  "username": "siddu123"
}
```

## Unauthorized Access

The protected Profile API requires a valid JWT token.

| Scenario | Expected Result |
|---|---|
| Valid JWT | 200 OK |
| Missing JWT | 401 Unauthorized |
| Invalid JWT | 401 Unauthorized |
| Expired JWT | 401 Unauthorized |

## Installation and Setup

### Prerequisites

- Java 21
- MySQL Server
- Git
- VS Code or another Java IDE
- Postman

### 1. Clone the Repository

```bash
git clone https://github.com/SiddarthaGurrala/SpringBoot-JWT-Authentication.git
```

### 2. Navigate to Project

```bash
cd SpringBoot-JWT-Authentication
```

### 3. Create MySQL Database

```sql
CREATE DATABASE user_auth;
```

### 4. Configure Database

Update `src/main/resources/application.properties` with your MySQL credentials.

```properties
spring.application.name=userauth

spring.datasource.url=jdbc:mysql://localhost:3306/user_auth
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

### 5. Build the Project

```powershell
.\mvnw.cmd clean install
```

### 6. Run the Application

```powershell
.\mvnw.cmd spring-boot:run
```

The application will run at:

http://localhost:8080

## Security

- Passwords are stored using BCrypt hashing.
- JWT tokens are used for stateless authentication.
- Protected endpoints require a valid authentication token.
- Spring Security manages access to protected
