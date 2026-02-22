# Microservice Multi Project

A Spring Boot microservices architecture demonstrating service-to-service communication using Feign Client and API Gateway.

## Architecture

- **Eureka Service** (Port 8761) - Service Discovery
- **API Gateway** (Port 8090) - Gateway for routing requests
- **Question Service** (Port 8092) - Manages questions
- **Quiz Service** (Port 8091) - Manages quizzes and communicates with Question Service
- **Common Module** - Shared DTOs (ApiResponse)

## Technologies

- Spring Boot 3.3.4
- Spring Cloud 2023.0.3
- PostgreSQL
- Eureka (Service Discovery)
- Spring Cloud Gateway
- OpenFeign (Service Communication)
- JPA/Hibernate

## Prerequisites

- Java 21
- PostgreSQL
- Maven

## Database Setup

Create PostgreSQL database:
```sql
CREATE DATABASE postgres;
```

## Build & Run

1. Build common module first:
```bash
cd common
mvn clean install
```

2. Start services in order:
```bash
# Eureka Service
cd eureka-service
mvn spring-boot:run

# Question Service
cd question-service
mvn spring-boot:run

# Quiz Service
cd quiz-service
mvn spring-boot:run

# API Gateway
cd api-gateway
mvn spring-boot:run
```

## API Endpoints

### Via API Gateway (http://localhost:8090)

**Question Service:**
- GET `/api/questions` - Get all questions
- POST `/api/questions` - Create question

**Quiz Service:**
- GET `/api/quizzes` - Get all quizzes
- POST `/api/quizzes` - Create quiz
- GET `/api/quizzes/questions` - Get questions from Question Service (via Feign)

## Service Communication

Quiz Service communicates with Question Service using **Feign Client**:
```java
@FeignClient(name = "question-service")
public interface QuestionClient {
    @GetMapping("/api/questions")
    ApiResponse getAllQuestions();
}
```

RestTemplate approach is commented out in the code for reference.

## Configuration

All services register with Eureka and use:
- `eureka.instance.prefer-ip-address=true`
- `eureka.instance.hostname=localhost`
