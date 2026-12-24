# Day 5 – JUnit, Mockito and Customer Search

For Day 5, I continued with the Customer Management API and focused on testing the code instead of only checking endpoints manually.

I added a customer name search endpoint and wrote tests for the service and controller layers. The service tests use Mockito for the repository dependency, while the controller tests use MockMvc to send requests without starting a separate server.

## What I worked on

- Added customer search by name.
- Made the search case-insensitive.
- Trimmed extra spaces from the search term.
- Added handling for blank or missing search terms.
- Wrote JUnit 5 service tests with Mockito.
- Used MockMvc to test the search controller endpoint.
- Added a Postman collection for trying the search requests.
- Added a test report and PR self-review checklist.

## Technologies

- Java 21
- Spring Boot 4
- Spring MVC
- Spring Data JPA
- JUnit 5
- Mockito
- MockMvc
- Maven
- MySQL
- Postman

## Search endpoint

| Method | Endpoint | Description |
| --- | --- | --- |
| GET | `/api/customers/search?name=him` | Finds customers whose names contain the search term |

The search ignores letter case. For example, `him` can match `Himesh`. A search term containing only spaces is rejected with HTTP 400. A valid search with no matches returns HTTP 200 and an empty array.

## Run the tests

Java 21 and Maven are required.

From this project directory:

```bash
mvn clean verify
```

The service and controller tests do not need a running MySQL instance because the repository and service dependencies are mocked in those tests.

## Run the application

The application uses MySQL for normal API operations. Create the `customer_management_db` database, then configure the connection using environment variables:

- `DB_URL` (default: `jdbc:mysql://localhost:3306/customer_management_db`)
- `DB_USERNAME` (default: `root`)
- `DB_PASSWORD` (set this to your local MySQL password)

Do not put your database password in `application.properties` or commit it to GitHub.

Run:

```bash
mvn spring-boot:run
```

Swagger UI:

[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

## Project notes

The repository mock is the boundary for service unit tests. The controller tests keep the controller real and mock the service, which lets the tests focus on request mapping and HTTP responses.

Test scenarios and execution evidence are recorded in [TEST-REPORT.md](docs/TEST-REPORT.md). The PR review checklist and design explanation are in [SELF-REVIEW.md](docs/SELF-REVIEW.md).

**Author:** Himesh Reddy
