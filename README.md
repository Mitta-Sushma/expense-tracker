# 💰 Expense Tracker REST API

A secure, production-ready Expense Tracker REST API built using **Spring Boot**. This application enables users to securely manage their personal expenses using **JWT Authentication**, **Role-Based Authorization**, **Pagination**, **Sorting**, **Dynamic Filtering**, **Docker**, and **Unit Testing**.

---

# 🚀 Features

- ✅ User Registration
- ✅ User Login
- ✅ JWT Authentication
- ✅ Spring Security
- ✅ Role-Based Authorization
- ✅ CRUD Operations for Expenses
- ✅ DTO Architecture
- ✅ Input Validation
- ✅ Global Exception Handling
- ✅ Pagination
- ✅ Sorting
- ✅ Dynamic Filtering using JPA Specifications
- ✅ Swagger/OpenAPI Documentation
- ✅ Unit Testing using JUnit 5 & Mockito
- ✅ Docker Containerization
- ✅ Docker Compose Support
- ✅ MySQL Database Integration

---

# 🛠 Tech Stack

## Backend
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate

## Database
- MySQL

## Authentication
- JWT (JSON Web Token)

## API Documentation
- Swagger / OpenAPI

## Testing
- JUnit 5
- Mockito

## Build Tool
- Maven

## Containerization
- Docker
- Docker Compose

---

# 📂 Project Structure

```
src
├── config
├── controller
├── dto
├── entity
├── exception
├── repository
├── security
├── service
├── specification
└── resources
```

---

# 🔐 Authentication

This project uses **JWT Authentication**.

After successful login:

- JWT Token is generated.
- Every protected endpoint requires:

```
Authorization: Bearer YOUR_JWT_TOKEN
```

---

# 📖 API Documentation

## Running Locally

Swagger UI

```
http://localhost:8080/swagger-ui/index.html
```

OpenAPI Docs

```
http://localhost:8080/v3/api-docs
```

## Running with Docker

Swagger UI

```
http://localhost:8081/swagger-ui/index.html
```

OpenAPI Docs

```
http://localhost:8081/v3/api-docs
```

---

# 🐳 Running with Docker

## Build Docker Image

```bash
docker build -t expense-tracker .
```

## Start Containers

```bash
docker compose up --build
```

---

# 💻 Running Locally

## 1. Clone Repository

```bash
git clone https://github.com/Mitta-Sushma/expense-tracker.git
```

## 2. Open the Project

Import the project into **IntelliJ IDEA**.

## 3. Configure MySQL

Create a MySQL database and update the datasource in:

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/expense_tracker
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

## 4. Build the Project

```bash
mvn clean install
```

## 5. Run the Application

Run:

```
ExpenseTrackerApplication.java
```

---

# 📌 Implemented Features

- ✔ JWT Authentication
- ✔ Spring Security
- ✔ CRUD Operations
- ✔ DTO Pattern
- ✔ Validation
- ✔ Global Exception Handling
- ✔ Pagination
- ✔ Sorting
- ✔ Dynamic Filtering using JPA Specifications
- ✔ Swagger Documentation
- ✔ Unit Testing
- ✔ Docker
- ✔ Docker Compose

---

# 📷 Screenshots

> Add screenshots here after deployment.

- Swagger UI
- Docker Containers
- MySQL Database
- API Testing using Postman

---

# 🎯 Future Improvements

- Refresh Token Authentication
- Email Verification
- Password Reset
- Expense Analytics Dashboard
- Monthly Reports
- File Upload Support
- CI/CD Pipeline
- Kubernetes Deployment
- Cloud Deployment (AWS / Azure / GCP)

---

# 👩‍💻 Author

**Mitta Sushma**

GitHub:
https://github.com/Mitta-Sushma

---

⭐ If you found this project useful, please consider giving it a **Star** on GitHub!