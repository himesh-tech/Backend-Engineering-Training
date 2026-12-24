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

## Local execution evidence

- Date: 24 December 2026
- Java version: Oracle JDK 21.0.13.1
- Maven version: Not recorded in the terminal output
- Tests run: 6
- Failures: 0
- Errors: 0
- Skipped: 0
- Build command: `mvn clean verify`
- Build result: BUILD SUCCESS
- Pull Request: [Day 5 practical PR #5](https://github.com/himesh-tech/Backend-Engineering-Training/pull/5)
- CI workflow: [Day 5 Maven Tests](https://github.com/himesh-tech/Backend-Engineering-Training/actions/workflows/day05-maven-ci.yml)

## Notes

Service tests use Mockito to replace the repository dependency. The controller tests use MockMvc with the Spring MVC test slice and a mocked service, so they do not require a running MySQL server.

The local test run completed all six tests successfully. The output also displayed a Mockito dynamic Java-agent warning; it did not cause any test failures.
