# Backend Engineering Training

A structured, hands-on journey covering Java, Git, backend development, REST APIs, testing, and software engineering practices.

## Daily Progress

### Day 1 – Git and GitHub
- Git and GitHub fundamentals
- Basic HTML files
- Repository management and version control

### Day 2 – Customer Transaction Management System
- Java 21 and Maven
- Object-oriented programming
- Customer registration and credit/debit transactions
- In-memory transaction search and customer summaries
- Unit testing with JUnit

### Day 3 – Customer Management REST API
- Spring Boot 4 and Java 21
- Inversion of Control (IoC), Spring beans, and constructor injection
- Layered architecture: Controller, Service, and Repository
- Request and response DTOs
- In-memory customer CRUD operations
- HTTP status codes and OpenAPI/Swagger documentation
- Unit tests with JUnit

**API operations:** create, list, retrieve, update, and delete customers.

**Run Day 3:** Open `Day-3/customer-management-api` and run:
```powershell
mvn test
mvn spring-boot:run
```

Swagger UI: http://localhost:8080/swagger-ui.html  
OpenAPI JSON: http://localhost:8080/v3/api-docs

> Day 3 uses temporary in-memory storage. Customer records are cleared when the application stops. Run the tests and API locally before treating the day as verified.

## Repository Structure

```text
Backend-Engineering-Training/
├── Day-1/
│   └── Day01/
├── Day-2/
│   └── Day02/
│       └── customer-transaction-app/
├── Day-3/
│   └── customer-management-api/
│       ├── src/
│       ├── docs/
│       ├── postman/
│       ├── pom.xml
│       └── README.md
└── README.md
```

## Author

**Himesh Reddy**
