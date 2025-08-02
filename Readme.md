# Scalable User Management API

This project is a robust, production-ready RESTful API built with Java and Spring Boot for managing user data. It uses MongoDB for persistent storage and is fully containerized with Docker for easy deployment and scalability.

## Features
- **Full CRUD Operations**: Create, Read, Update, and Delete users.
- **RESTful Endpoints**: Clean, predictable API endpoints.
- **NoSQL Database**: Uses MongoDB for scalable and flexible data storage.
- **Containerized**: Includes a multi-stage Dockerfile for building a lightweight, production-ready container.

## Technologies Used
- **Java 17**
- **Spring Boot**
-   Spring Web
-   Spring Data MongoDB
- **Maven**
- **MongoDB**
- **Docker**

---
## Prerequisites
Before you begin, ensure you have the following installed:
- Java JDK 17 or later
- Apache Maven
- Docker Desktop (and it must be running)
- MongoDB (running either locally or as a Docker container)

---
## How to Run

There are two ways to run this application:

### 1. Using Maven (for local development)
This method runs the application directly on your machine.

1.  **Clone the repository:**
    ```bash
    git clone <your-repository-url>
    cd <your-project-directory>
    ```
2.  **Ensure MongoDB is running.**
3.  **Run the application:**
    ```bash
    mvn spring-boot:run
    ```
The API will be available at `http://localhost:8080`.

### 2. Using Docker (for production/deployment)
This method packages the application into a container and runs it.

1.  **Clone the repository.**
2.  **Build the application JAR file:**
    ```bash
    mvn clean package
    ```
3.  **Build the Docker image:**
    ```bash
    docker build -t user-api .
    ```
4.  **Run the Docker container:**
    ```bash
    docker run -p 8080:8080 --name my-user-api user-api
    ```
The API will be available at `http://localhost:8080`.

---
## API Endpoints

The base URL for all endpoints is `http://localhost:8080/api/users`.

#### Get All Users
- **Method**: `GET`
- **URL**: `/`
- **Curl Example**:
  ```bash
  curl http://localhost:8080/api/users