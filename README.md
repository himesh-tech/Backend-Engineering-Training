# Backend Engineering Training

A hands-on learning journey focused on Java, Git, backend development, REST APIs, and software engineering.

## Daily Progress

### Day 1 – Git and GitHub
- Practised Git and GitHub fundamentals.
- Created basic HTML files.
- Worked with repositories, commits, and version control.

### Day 2 – Customer Transaction Management System
- Built a Java 21 console application using Maven.
- Used object-oriented programming to manage customer records.
- Added credit and debit transactions.
- Implemented transaction search and customer summaries.
- Added unit tests using JUnit.

### Day 3 – Customer Management REST API
- Built a REST API using Spring Boot 4 and Java 21.
- Practised IoC, Spring beans, and constructor injection.
- Organised the application into Controller, Service, and Repository layers.
- Used request and response DTOs.
- Implemented in-memory customer CRUD operations.
- Added HTTP status handling and Swagger/OpenAPI documentation.
- Added unit tests using JUnit.

**API operations:** Create, list, retrieve, update, and delete customers.

**Run the Day 3 application:**

```powershell
cd Day-3/customer-management-api
mvn test
mvn spring-boot:run
```

Swagger UI: http://localhost:8080/swagger-ui.html

OpenAPI JSON: http://localhost:8080/v3/api-docs

Note: Day 3 currently uses in-memory storage, so customer records are cleared when the application stops.

## Author

**Himesh Reddy**
