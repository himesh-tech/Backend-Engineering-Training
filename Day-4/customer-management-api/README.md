# Day 4 – Customer Management API

For Day 4 of my backend engineering training, I continued working on the Customer Management API using Spring Boot and Java 21.

This time, I focused on making the API handle invalid inputs properly and making it easier to retrieve customer records. I worked on request validation, exception handling, search, and pagination.

## What I worked on

- Added request validation using Jakarta Bean Validation.
- Used `@Valid` to validate incoming request data.
- Added a global exception handler to handle errors consistently.
- Worked on standardising API responses.
- Added customer search functionality.
- Implemented pagination to retrieve customer records in smaller sets.
- Used appropriate HTTP status codes for successful and unsuccessful requests.
- Prepared API requests for testing using Postman.

## Technologies used

- Java 21
- Spring Boot
- Maven
- Spring MVC
- Jakarta Bean Validation
- JUnit
- Postman

## API features

| Feature | Description |
| --- | --- |
| Customer CRUD | Create, view, update and delete customers |
| Validation | Check incoming request data |
| Exception handling | Return consistent error responses |
| Search | Find customers using search criteria |
| Pagination | Retrieve records page by page |
| API testing | Test endpoints and error scenarios |

## Running the project

Make sure Java 21 and Maven are installed.

Open a terminal inside this project folder and run:

```bash
mvn clean test
```

To start the application:

```bash
mvn spring-boot:run
```

The application runs on:

`http://localhost:8080`

## Testing the API

The API can be tested using Swagger UI or the Postman collection available in the `postman` folder.

Swagger UI:

[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

During testing, check both successful requests and invalid inputs. Also verify that search and pagination return the expected customer records.

## What I learned

This day helped me understand that building an API is not just about creating endpoints. It is also important to validate incoming data, handle errors properly, and make responses easier for clients to work with.

I also got more practice with searching and pagination, which are useful when working with APIs that handle larger sets of records.

**Author:** Himesh Reddy
