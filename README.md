# Student Management System

A microservices-based Student Management System developed

using Java 21, Spring Boot, Spring Cloud, and Oracle Database.

## Project Overview

This project demonstrates the development of RESTful APIs

using a microservices architecture.

It supports student, school, and tuition management through

independent microservices.

## Technologies Used

- Java 21

- Spring Boot

- Spring Cloud Gateway

- Netflix Eureka Server

- OpenFeign

- Spring Data JPA / Hibernate

- Oracle Database

- Maven

- Docker

- Git and GitHub

- Postman

## Microservices

### 1. ServiceRegistry

- Implements Netflix Eureka Server

- Enables service registration and discovery

- Port: 8761

### 2. StudentService

- Manages student-related operations

- Implements RESTful APIs

- Uses Oracle Database

- Port: 8081

### 3. SchoolService

- Handles school-related operations

- Communicates with other services

- Port: 8082

### 4. TuitionService

- Handles tuition-related operations

- Supports the microservices architecture

### 5. APIGateway

- Central entry point for API requests

- Uses Spring Cloud Gateway

- Routes requests using service discovery

- Port: 8080

## Architecture

The application follows a layered architecture:

- Controller Layer

- Service Layer

- Repository Layer

- DTO Layer

## Microservices Communication

- Eureka enables service discovery.

- OpenFeign supports service-to-service communication.

- Spring Cloud Gateway routes incoming API requests.

- Oracle Database provides persistent data storage.

## Docker Implementation

The following services have been containerized and tested:

- ServiceRegistry

- StudentService

- APIGateway

Docker images use a Java 21 runtime.

A Docker bridge network enables communication between

the microservices.

Oracle Database runs on the Windows host during local

development.

## CI/CD

Jenkins integration is in progress.

Planned pipeline stages:

1. Retrieve source code from GitHub

2. Build using Maven

3. Execute automated tests

4. Package executable JAR files

5. Build Docker images

6. Deploy containers

## Future Enhancements

- Dockerize SchoolService and TuitionService

- Implement Docker Compose

- Complete Jenkins CI/CD integration

- Improve automated testing

- Deploy the application to a Linux environment

## Author

Raghaveni Kakarlamudi
