# 🚀 Social Media Platform API

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4-brightgreen?logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue?logo=postgresql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build%20Tool-C71A36?logo=apachemaven&logoColor=white)
![Lombok](https://img.shields.io/badge/Lombok-Enabled-red)
![REST API](https://img.shields.io/badge/API-REST-blue)
![Status](https://img.shields.io/badge/Status-In%20Development-yellow)

---

## 📌 About The Project

**Social Media Platform API** is a backend RESTful application inspired by professional networking platforms like LinkedIn.

The system allows registered authors to create profiles and publish posts. Posts are connected to existing authors, meaning a post cannot be created without a valid author account.

The project demonstrates a clean backend architecture using **Spring Boot**, **DTO pattern**, **JPA/Hibernate**, validation, exception handling, and CRUD operations.

Built during the **SheCanCODE Bootcamp — Backend Phase 1**  
Module covered:

- DTOs
- Lombok
- CRUD Operations
- Business Logic
- Validation
- REST API Development

---

# ✨ Features

✅ Create and manage authors  
✅ Create, update, delete and retrieve posts  
✅ DTO-based request and response handling  
✅ Input validation  
✅ Duplicate data checking  
✅ Global exception handling  
✅ Database relationship management  
✅ Clean layered architecture  
✅ PostgreSQL database integration  

---

# 🛠 Tech Stack

| Technology | Purpose |
|---|---|
| ☕ Java 21 | Programming language |
| 🌱 Spring Boot 3.4 | Backend framework |
| 🌐 Spring Web | REST API development |
| 🗄 Spring Data JPA | Database communication |
| 🐘 PostgreSQL | Relational database |
| 🔥 Hibernate | ORM framework |
| 🧩 Lombok | Reduces boilerplate code |
| ✅ Jakarta Validation | Input validation |
| 📦 Maven | Dependency management |
| 🧪 Postman | API testing |

---

# 🏗 Architecture

The project follows a **layered architecture**:

```
              Client
                |
                ↓
        Controller Layer
                |
                ↓
          Service Layer
                |
                ↓
        Repository Layer
                |
                ↓
            Database
```

## Layer Responsibilities

### 🎮 Controller
Handles:
- HTTP requests
- API responses
- Request validation

No business logic is written here.

---

### 🧠 Service
Contains application rules:

- checking existing users
- handling business decisions
- managing relationships
- processing data

---

### 💾 Repository

Uses Spring Data JPA:

- database communication
- CRUD operations
- query generation

---

### 📦 DTO

Data Transfer Objects are used instead of exposing database entities directly.

Benefits:

- protects database structure
- controls API responses
- improves security
- separates database and API design

---

### ⚠ Exception Handling

A global exception handler provides clean API errors using:

`@RestControllerAdvice`

Example:

```json
{
 "status":404,
 "message":"Author not found"
}
```

---

# 📂 Project Structure

```
src/main/java/com/shecancode/socialmediaapi/

├── entity/
│   ├── Author.java
│   ├── Post.java
│   └── Visibility.java
│
├── dto/
│   ├── author/
│   └── post/
│
├── repository/
│   ├── AuthorRepository.java
│   └── PostRepository.java
│
├── service/
│   ├── AuthorService.java
│   └── PostService.java
│
├── controller/
│   ├── AuthorController.java
│   └── PostController.java
│
├── exception/
│   ├── ResourceNotFoundException.java
│   ├── DuplicateResourceException.java
│   └── GlobalExceptionHandler.java
│
└── SocialMediaApiApplication.java
```

---

# 🗃 Database Model

## 👤 Author Entity

| Field | Type | Description |
|-|-|-|
| id | Long | Auto generated |
| fullName | String | Minimum 5 characters |
| username | String | Unique username |
| email | String | Unique email |
| bio | Text | Optional biography |
| createdAt | DateTime | Created automatically |

---

## 📝 Post Entity

| Field | Type | Description |
|-|-|-|
| id | Long | Auto generated |
| title | String | 10-100 characters |
| content | String | 50-2000 characters |
| visibility | Enum | PUBLIC / PRIVATE |
| createdBy | Author | Post owner |
| createdAt | DateTime | Creation date |

---

Relationship:

```
Author 1 -------- * Post
```

One author can have many posts.

---

# 🔗 API Endpoints

## 👤 Author APIs

| Method | Endpoint | Description |
|-|-|-|
| POST | `/api/authors` | Create author |
| GET | `/api/authors` | Get all authors |
| GET | `/api/authors/{id}` | Find author |
| GET | `/api/authors/username/{username}` | Find by username |
| GET | `/api/authors/email/{email}` | Find by email |
| PATCH | `/api/authors/{id}/bio` | Update bio |
| PUT | `/api/authors/{id}/profile` | Update profile |
| DELETE | `/api/authors/{id}` | Delete author |

---

## 📝 Post APIs

| Method | Endpoint | Description |
|-|-|-|
| POST | `/api/posts` | Create post |
| GET | `/api/posts` | Get posts |
| GET | `/api/posts/{id}` | Find post |
| GET | `/api/posts/author/{authorId}` | Posts by author |
| PUT | `/api/posts/{id}` | Update post |
| DELETE | `/api/posts/{id}` | Delete post |
| DELETE | `/api/posts/author/{authorId}` | Delete author's posts |

---

# ⚙️ Installation & Setup

## Requirements

Before running the project install:

- Java 21
- Maven
- PostgreSQL

---

## 1. Clone Repository

```bash
git clone https://github.com/Raissa427/social-media-platform-api.git

cd social-media-platform-api
```

---

## 2. Create Database

PostgreSQL:

```sql
CREATE DATABASE social_media_db;
```

---

## 3. Configure Database

Update:

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/social_media_db

spring.datasource.username=your_username

spring.datasource.password=your_password


spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true
```

---

## 4. Run Application

Using Maven:

```bash
./mvnw spring-boot:run
```

Application starts:

```
http://localhost:8080
```

---

# 🧪 Testing

Use:

- Postman
- IntelliJ HTTP Client


Recommended testing order:

1. Create Author
2. Retrieve Author
3. Create Post using authorId
4. Update/Delete resources

---

# 🚨 Error Responses

Example:

```json
{
 "timestamp":"2026-06-23T10:15:30",
 "status":404,
 "message":"Author not found with id: 10"
}
```

HTTP Status:

| Code | Meaning |
|-|-|
|200|Success|
|201|Created|
|204|Deleted successfully|
|400|Validation error|
|404|Not found|
|409|Duplicate resource|

---

# 👩‍💻 Author

Developed by:

**Raissa Numubyeyi Irumva**

🎓 Final-year Software Engineering Student  
🏫 Adventist University of Central Africa (AUCA)  
🚀 SheCanCODE Backend Phase 1 Participant — Igire Rwanda Organization


⭐ If you like this project, consider giving it a star!
