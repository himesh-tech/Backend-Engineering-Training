# Day 3 - Customer Management API

A Spring Boot REST API demonstrating IoC, Spring beans, constructor injection, layered architecture, DTOs, application properties, and in-memory CRUD.

## Technology
- Java 21
- Spring Boot 4.1.2
- Maven and Spring MVC
- springdoc-openapi / Swagger UI
- Java HashMap for temporary storage

## Layers
`Client -> Controller -> Service -> Repository -> HashMap`

- Controller maps HTTP requests and responses.
- Service contains customer operations.
- Repository stores and retrieves customer records.
- Model represents the internal customer.
- Request/response DTOs define the API data contract.

Dependencies are provided through constructors. No field injection is used.

## Run locally
Requirements: JDK 21 and Maven.

```powershell
java -version
mvn -version
mvn test
mvn spring-boot:run
```

The API runs at http://localhost:8080.

## Endpoints

| Method | URL | Success |
|---|---|---:|
| POST | /api/customers | 201 Created |
| GET | /api/customers | 200 OK |
| GET | /api/customers/{id} | 200 OK |
| PUT | /api/customers/{id} | 200 OK |
| DELETE | /api/customers/{id} | 204 No Content |

Unknown IDs return 404 Not Found.

### Example request body
```json
{
  "name": "Himesh",
  "email": "himesh@example.com"
}
```

## OpenAPI
- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

## Tests
Run `mvn test`. Service tests cover create/read, update, delete, and not-found behavior.

## Learning note
This exercise intentionally uses in-memory storage. All customer data is lost when the application stops; database persistence is outside the Day 3 scope.

## Completion evidence
Run the app and tests on your computer, then capture successful POST, GET, PUT, DELETE, and Swagger UI screenshots. These local runtime checks must be completed before marking Day 3 as verified.
