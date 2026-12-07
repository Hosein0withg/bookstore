# Bookstore REST API

A RESTful API for managing a bookstore, built with **Spring Boot (Java 21)**, **Spring Data JPA (H2 Database)**, and **Redis** for caching.  
It supports creating, updating, and searching books by name or ISBN with input validation and centralized exception handling.

---

## How to Run

### 1. Start Redis using Docker
```bash
docker run -d --name my-redis -p 6379:6379 redis

    Note: If the container already exists, simply start it with:
    docker start my-redis
```

### 2. Run the Spring Boot Application
```bash
.\mvnw.cmd spring-boot:run
```

### 3. API Documentation (Swagger UI)
```
Once the application is running, you can explore and test all endpoints via Swagger UI:

🔗 http://localhost:8080/swagger-ui.html
