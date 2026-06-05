# 📚 Library Management System API

A backend REST API built with Spring Boot for managing books, users, and borrowing operations in a library environment.

This project was developed to strengthen core backend development concepts including layered architecture, REST APIs, database relationships, validation, exception handling, and business logic implementation using Java and Spring Boot.

---

## 🚀 Features

### 📖 Book Management

* Add new books
* View all books
* View book details by ID
* Update book information
* Delete books
* Track available copies

### 👨‍🎓 User Management

* Register library users
* View user details
* Manage user records

### 🔄 Borrow & Return System

* Borrow books
* Return borrowed books
* Update book availability automatically
* Prevent invalid borrowing operations

### ✅ Validation & Error Handling

* Request validation using Jakarta Validation
* Global exception handling
* Meaningful API responses
* Resource not found handling

### 🗄️ Database Management

* JPA/Hibernate entity mapping
* Entity relationships
* MySQL database integration
* Automatic schema generation

---

## 🛠️ Tech Stack

| Technology         | Purpose               |
| ------------------ | --------------------- |
| Java 21            | Programming Language  |
| Spring Boot        | Application Framework |
| Spring Web         | REST APIs             |
| Spring Data JPA    | Database Access       |
| Hibernate          | ORM                   |
| MySQL              | Database              |
| Lombok             | Boilerplate Reduction |
| Maven              | Dependency Management |
| Jakarta Validation | Input Validation      |

---

## 📂 Project Structure

```text
src/main/java/com/library

├── controller
├── service
├── repository
├── entity
├── dto
├── exception
├── config
└── LibraryApplication
```

---

## 🏗️ Architecture

```text
Client
   │
   ▼
Controller
   │
   ▼
Service
   │
   ▼
Repository
   │
   ▼
Database
```

The project follows a layered architecture to ensure separation of concerns and maintainability.

---

## 🔗 Entity Relationships

```text
User
 │
 │ 1
 │
 ▼
BorrowRecord
 ▲
 │
 │ Many
 │
Book
```

The system manages borrowing transactions while maintaining relationships between users and books.

---

## 📌 Sample API Endpoints

### Books

```http
GET    /api/books
GET    /api/books/{id}
POST   /api/books
PUT    /api/books/{id}
DELETE /api/books/{id}
```

### Users

```http
GET    /api/users
GET    /api/users/{id}
POST   /api/users
PUT    /api/users/{id}
DELETE /api/users/{id}
```

### Borrowing

```http
POST   /api/borrow
POST   /api/return
```

---

## ⚙️ Getting Started

### Clone Repository

```bash
git clone <repository-url>
```

### Navigate to Project

```bash
cd library-management-system
```

### Configure Database

Update the following properties in:

```properties
src/main/resources/application.properties
```

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/library_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### Run Application

```bash
mvn spring-boot:run
```

Application starts on:

```text
http://localhost:8080
```

---

## 📈 Concepts Practiced

* RESTful API Design
* Spring Boot Fundamentals
* Dependency Injection
* Layered Architecture
* Entity Relationships
* CRUD Operations
* Validation
* Exception Handling
* Repository Pattern
* Service Layer Design
* Hibernate/JPA
* Git & GitHub Workflow

---

## 🚧 Current Status

This project is actively being improved as part of a backend development learning journey.

Planned improvements include:

* DTO-based architecture
* Pagination
* Search APIs
* Advanced filtering
* Authentication & Authorization
* API documentation using Swagger/OpenAPI
* Unit and Integration Testing

---

## 🎯 Learning Objective

The primary goal of this project is to gain hands-on experience building production-style backend applications using Spring Boot and industry-standard development practices.

---

## 👨‍💻 Author

**Syam Prasad**

Backend Developer (Java & Spring Boot)

---

⭐ If you found this project useful, consider giving it a star.
