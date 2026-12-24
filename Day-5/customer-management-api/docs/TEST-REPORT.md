# Day 5 – Test Report

## Scope

The Day 5 practical adds customer name search and automated tests around the service and controller layers.

## Test coverage

| Test class | Scenario | Expected result |
| --- | --- | --- |
| CustomerServiceTest | Matching name, ignoring case | Matching customer responses |
| CustomerServiceTest | No matching customer | Empty list |
| CustomerServiceTest | Blank search name | HTTP 400 status exception |
| CustomerServiceTest | Null search name | HTTP 400 status exception |
| CustomerControllerTest | Search endpoint with matches | HTTP 200 and expected JSON |
| CustomerControllerTest | Search endpoint without matches | HTTP 200 and empty JSON array |

## Run locally

From the project directory:

```bash
mvn clean verify
```

## Execution evidence

Fill this section after running the tests on your machine. Do not record a passing result until Maven reports BUILD SUCCESS.

- Date:
- Java version:
- Maven version:
- Tests run:
- Failures:
- Errors:
- Skipped:
- Build result:
- Commit:
- Pull Request:
- CI workflow:

## Notes

Service tests use Mockito to replace the repository dependency. The controller tests use MockMvc with the Spring MVC test slice and a mocked service, so they do not require a running MySQL server.
