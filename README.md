# URL Shortener API

A robust and scalable URL Shortening API built with Java and Spring Boot. This application allows users to convert long URLs into easy-to-share short codes, and reliably redirects those short codes back to their original destinations.

## Features

- **URL Shortening**: Generate an 8-character unique short code for any given long URL.
- **URL Resolution**: Instantly redirect from a short code back to the original URL.
- **URL Expiration**: Automatically expire URLs after 30 days to keep the system clean.
- **User Management & Security**: Secured with Spring Security and JWT, allowing URLs to be tied to specific authenticated users.
- **Persistent Storage**: Utilizes MySQL to reliably store users, original URLs, and their corresponding short codes.

## Tech Stack

- **Java 17**
- **Spring Boot 3.3.x**
  - Spring Web
  - Spring Data JPA
  - Spring Security
- **JSON Web Tokens (JWT)** for Authentication
- **MySQL** Database
- **Lombok** for boilerplate code reduction
- **Maven** for dependency management

## Prerequisites

- Java 17 or higher
- Maven
- MySQL Server running locally on port 3306

## Database Configuration

The application is configured to connect to a local MySQL database named `url_shortner`. Ensure your MySQL server is running and update the credentials in `src/main/resources/application.yml` if necessary:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/url_shortner?createDatabaseIfNotExist=true
    username: root
    password: root
```

## Running the Application

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd urlshortner
   ```

2. **Build the project using Maven:**
   ```bash
   ./mvnw clean install
   ```

3. **Run the Spring Boot application:**
   ```bash
   ./mvnw spring-boot:run
   ```

The server will start on `http://localhost:8080`.

## API Overview

*(Note: Most endpoints are secured and require a valid JWT token in the `Authorization: Bearer <token>` header.)*

- **POST `/api/urls/shorten`**: Shorten a new URL.
- **GET `/{shortCode}`**: Redirect to the original URL associated with the short code.

## License

This project is licensed under the MIT License.
