# Day 3 – Customer Management API

For Day 3 of my backend engineering training, I built a Customer Management REST API using Spring Boot and Java 21.

The idea was to understand how a Spring Boot application handles API requests and how different layers work together. I also wanted to get some practical experience with CRUD operations.

## What I worked on

- Created REST endpoints for managing customers.
- Used a Controller, Service, and Repository structure.
- Practised Inversion of Control (IoC) and constructor injection.
- Used Spring-managed beans.
- Created separate request and response DTOs.
- Configured the application using `application.properties`.
- Added Swagger UI to test the API.

## Technologies used

- Java 21
- Spring Boot 4.1.2
- Maven
- Spring MVC
- JUnit
- Swagger / OpenAPI

## How the application works

The application follows a simple layered structure:

```text
Client / Swagger
       |
       v
CustomerController
       |
       v
CustomerService
       |
       v
CustomerRepository
       |
       v
HashMap (In-Memory Storage)
```

The controller receives requests, the service handles the customer operations, and the repository manages the customer data.

I used constructor injection to pass dependencies between these layers.

## API Endpoints

| Method | Endpoint | Purpose |
| ------ | -------- | ------- |
| POST | `/api/customers` | Create a customer |
| GET | `/api/customers` | Get all customers |
| GET | `/api/customers/{id}` | Get a customer by ID |
| PUT | `/api/customers/{id}` | Update a customer |
| DELETE | `/api/customers/{id}` | Delete a customer |

## Running the project

Make sure Java 21 and Maven are installed.

Open a terminal inside this project folder and run:

```bash
mvn test
```

To start the application:

```bash
mvn spring-boot:run
```

The application runs on:

`http://localhost:8080`

## Testing the API

I used Swagger UI to test the endpoints.

Open:

[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

I tested the following operations:

- Created a customer and received `201 Created`.
- Retrieved the customer and received `200 OK`.
- Updated the customer and received `200 OK`.
- Deleted the customer and received `204 No Content`.
- Tried retrieving the deleted customer and received `404 Not Found`.
- Checked the customer list after deletion and received an empty array.

I also ran the Maven test suite.

**Test result:** 4 tests passed, with 0 failures and 0 errors.

## What I learned

This project helped me understand how a basic Spring Boot REST API is organised. I got practical experience with dependency injection, separating application responsibilities into layers, handling HTTP requests, and testing CRUD operations.

**Author:** Himesh Reddy
