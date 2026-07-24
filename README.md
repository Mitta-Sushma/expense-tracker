# 💰 Expense Tracker REST API

A production-ready Expense Tracker REST API built using Spring Boot. This application allows users to securely manage their personal expenses with JWT Authentication, Role-Based Authorization, Pagination, Filtering, Sorting, Docker, Railway MySQL, and Unit Testing.

---

## 🌐 Live Demo

### 🚀 Live API
https://expense-tracker-m1sw.onrender.com

### 📖 Swagger API Documentation
https://expense-tracker-m1sw.onrender.com/swagger-ui/index.html

---

## 🚀 Features

- User Registration
- User Login
- JWT Authentication
- Spring Security
- Role-Based Authorization
- CRUD Operations for Expenses
- DTO Pattern
- Input Validation
- Global Exception Handling
- Pagination
- Sorting
- Dynamic Filtering (JPA Specifications)
- Swagger/OpenAPI Documentation
- Unit Testing (JUnit 5 & Mockito)
- Docker Support
- Railway MySQL Integration
- Render Cloud Deployment

---

## 🛠 Tech Stack

### Backend
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate

### Database
- MySQL (Railway)

### Authentication
- JWT (JSON Web Token)

### API Documentation
- Swagger / OpenAPI

### Testing
- JUnit 5
- Mockito

### Build Tool
- Maven

### Containerization
- Docker
- Docker Compose

### Deployment
- Render
- Railway

---

## 📂 Project Structure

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

## 🔐 Authentication

This project uses JWT Authentication.

After successful login:

- A JWT Token is generated.
- Every protected endpoint requires:

```
Authorization: Bearer YOUR_JWT_TOKEN
```

---

## 📖 API Documentation

Swagger UI

```
https://expense-tracker-m1sw.onrender.com/swagger-ui/index.html
```

---

## 🐳 Running with Docker

Build Docker Image

```bash
docker build -t expense-tracker .
```

Run Docker Compose

```bash
docker-compose up --build
```

---

## 💻 Run Locally

### Clone Repository

```bash
git clone https://github.com/Mitta-Sushma/expense-tracker.git
```

### Open Project

Import into IntelliJ IDEA.

### Configure Database

Update:

```
application.properties
```

### Run

Run:

```
ExpenseTrackerApplication.java
```

---

## 📸 Screenshots

### Swagger UI

![Swagger UI](screenshots/swagger-ui.png)

![img_10.png](img_10.png)

---

### Register API

![img.png](img.png)

![img_1.png](img_1.png)

---

### Login API

![img_2.png](img_2.png)

![img_3.png](img_3.png)

---

### Expense APIs

![img_5.png](img_5.png)

![img_6.png](img_6.png)

---

### Railway Database

![img_7.png](img_7.png)

![img_8.png](img_8.png)

---

### Render Deployment

![img_9.png](img_9.png)

URL: https://expense-tracker-m1sw.onrender.com

---

## ✅ Implemented Features

- JWT Authentication
- Spring Security
- Role-Based Authorization
- CRUD Operations
- DTO Pattern
- Validation
- Global Exception Handling
- Pagination
- Sorting
- Dynamic Filtering (JPA Specifications)
- Swagger Documentation
- Unit Testing
- Docker
- Docker Compose
- Railway MySQL
- Render Deployment

---

## 🎯 Future Improvements

- Refresh Token
- Email Verification
- Password Reset
- Expense Analytics Dashboard
- Monthly Reports
- File Upload Support
- Integration Testing
- CI/CD Pipeline
- Kubernetes Deployment

---

## 👩‍💻 Author

**Mitta Sushma**

GitHub:
https://github.com/Mitta-Sushma

---

⭐ If you found this project useful, please consider giving it a Star.
