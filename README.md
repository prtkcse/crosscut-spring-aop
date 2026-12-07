# CrossCut – Spring Boot AOP Logging & Performance Monitoring

## Overview

CrossCut is a Spring Boot application demonstrating Aspect-Oriented Programming (AOP) through two important cross-cutting concerns: centralized method logging and performance monitoring.

The application implements an Expense Reimbursement Management System where employees can submit expense claims and administrators can retrieve and approve them.

Instead of implementing logging and performance measurement inside individual business methods, CrossCut uses Spring AOP to intercept method executions and apply these concerns independently of business logic.

## Key Features

### 1. Centralized Logging

Implements the following Spring AOP advice:

- `@Before`: Records method entry and input arguments.
- `@After`: Records method exit regardless of execution outcome.
- `@AfterReturning`: Records successful method return values.
- `@AfterThrowing`: Records exceptions thrown by business methods.

### 2. Performance Monitoring

Uses `@Around` advice to:

- Measure method execution time.
- Record execution duration using Micrometer Timer.
- Maintain slow-call counts using Micrometer Counter.
- Compare execution time against a configurable threshold.
- Generate warnings when methods exceed the configured threshold.

### 3. Custom Annotations

Two custom annotations control which methods are intercepted:

- `@Loggable`
- `@TrackPerformance`

### 4. Expense Claim Management

- Submit expense claims.
- Retrieve individual claims.
- Retrieve all claims.
- Approve submitted claims.
- Validate incoming requests.
- Handle application exceptions centrally.

### 5. Database Management

- MySQL persistence using Spring Data JPA.
- Flyway database migrations.
- Hibernate schema validation.

## Architecture

```text
                  REST API
                     |
                     v
          ExpenseClaimController
                     |
                     v
              Spring AOP
              /        \
             /          \
      LoggingAspect   PerformanceAspect
             \          /
              \        /
                     |
                     v
           ExpenseClaimService
                     |
                     v
          ExpenseClaimRepository
                     |
                     v
                  MySQL

       PerformanceAspect
              |
              v
       Micrometer Metrics
              |
              v
       Spring Boot Actuator
```

## AOP Advice Demonstrated

| Advice | Responsibility |
|---|---|
| @Before | Method entry and arguments |
| @After | Method exit |
| @AfterReturning | Successful return values |
| @AfterThrowing | Exception logging |
| @Around | Execution time and metrics |

## Technology Stack

- Java 21
- Spring Boot 3.5.7
- Spring AOP
- Spring Data JPA
- Spring Web
- Spring Validation
- MySQL
- Flyway
- Micrometer
- Spring Boot Actuator
- Maven

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/claims | Submit an expense claim |
| GET | /api/claims | Retrieve all claims |
| GET | /api/claims/{id} | Retrieve a claim |
| PATCH | /api/claims/{id}/approve | Approve a claim |

## Monitoring Endpoints

| Endpoint | Description |
|---|---|
| /actuator/health | Application health |
| /actuator/metrics/app.method.execution | Method execution metrics |
| /actuator/metrics/app.method.slow.calls | Slow method counter |

## Configuration

Configure the MySQL connection in `application.properties`.

The slow-call threshold is configurable:

```properties
app.aop.performance.slow-call-threshold-ms=500
```

## Running the Application

1. Install Java 21, Maven and MySQL.
2. Create the database:

```sql
CREATE DATABASE crosscut_db;
```

3. Configure MySQL credentials in `application.properties`.
4. Build the application:

```bash
mvn clean install
```

5. Start the application:

```bash
mvn spring-boot:run
```

6. Access the APIs at `http://localhost:8080/api/claims`.

Flyway automatically applies database migrations during startup.

## Design Principles Demonstrated

- Separation of concerns.
- Aspect-Oriented Programming.
- Declarative method interception.
- Centralized logging.
- Centralized performance monitoring.
- Custom runtime annotations.
- Metrics instrumentation.
- Configuration-driven monitoring.
- Exception handling.
- Database migration management.

## Important Spring AOP Considerations

Spring AOP uses proxies to intercept method invocations. Consequently, self-invocation within the same class does not pass through the Spring proxy and will not trigger the corresponding advice.

## SonarCloud Integration

SonarCloud Project Link : https://sonarcloud.io/project/overview?id=prtkcse_crosscut-spring-aop

SonarCloud Project Screenshot :

<img width="943" height="466" alt="image" src="https://github.com/user-attachments/assets/09c915ee-3afa-436b-813e-2e3a07586fca" />


