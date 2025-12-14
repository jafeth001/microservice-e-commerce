# E-Commerce Microservices Project

This project is a microservices-based e-commerce system built with Spring Boot and Spring Cloud. It consists of multiple services that work together to provide a complete e-commerce solution.

## Services Overview

### 1. Registry Service (Eureka Server)
Service discovery server that allows microservices to find and communicate with each other.

- **Port**: 8761
- **Technology**: Spring Cloud Netflix Eureka Server

### 2. Product Service
Manages product information and integrates with inventory updates through Kafka.

- **Port**: 8081
- **Features**:
  - CRUD operations for products
  - MongoDB integration for data persistence
  - Kafka consumer for inventory updates
  - Validation and exception handling

### 3. Inventory Service
Handles inventory management and communicates product availability status.

- **Port**: 8082
- **Features**:
  - Inventory tracking
  - Kafka producer for sending inventory updates
  - Integration with Product Service via WebClient
  - Stock status management (IN_STOCK, OUT_OF_STOCK, LOW_STOCK)

### 4. User Service
Handles user authentication, registration, and authorization.

- **Port**: 8083
- **Features**:
  - JWT-based authentication
  - User registration and login
  - Password reset functionality
  - Role-based access control (USER, ADMIN)
  - Spring Security integration

### 5. Gateway Service
API Gateway that routes requests to appropriate microservices.

- **Technology**: Spring Cloud Gateway
- **Features**:
  - Request routing
  - Load balancing
  - Circuit breaker (Resilience4J)

### 6. Config Service
Centralized configuration management.

- **Technology**: Spring Cloud Config Server
- **Features**:
  - Externalized configuration
  - Version-controlled configuration files

### 7. Order Service (Planned)
Will handle customer order management.

- **Status**: To be implemented

## Technology Stack

- **Java 17**
- **Spring Boot 3.5.7**
- **Spring Cloud 2025.0.0**
- **MongoDB** - Database
- **Apache Kafka** - Event streaming
- **Maven** - Build tool
- **Project Lombok** - Boilerplate code reduction
- **JUnit 5** - Testing framework

## Prerequisites

1. Java 17 JDK
2. Maven 3.9+
3. MongoDB instance
4. Apache Kafka instance
5. IDE (IntelliJ IDEA recommended)

## Installation & Setup

1. Clone the repository:
