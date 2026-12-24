# Day 5 – Pull Request Self-Review

## Feature

Customer name search with service unit tests and controller tests.

## Self-review checklist

- [ ] Search endpoint uses a clear REST route and query parameter.
- [ ] Search ignores letter case.
- [ ] Leading and trailing spaces are removed before repository lookup.
- [ ] Blank and null search terms are rejected.
- [ ] Service tests cover matching, no-match and invalid-input cases.
- [ ] Mockito is used at the repository boundary.
- [ ] Controller tests exercise the HTTP endpoint through MockMvc.
- [ ] Tests assert response status and JSON content.
- [ ] No database credentials or other secrets are committed.
- [ ] No generated target files or IDE files are committed.
- [ ] `mvn clean verify` completes successfully.
- [ ] Git diff has been reviewed.
- [ ] CI result has been checked.

## Design explanation

The search request enters through `CustomerController` as a query parameter. The controller delegates to `CustomerService`, which rejects blank input, trims the search term and calls the repository's case-insensitive derived query method. The service maps entities to response DTOs before returning them.

The service unit tests mock `CustomerRepository`, keeping the tests focused on service behaviour without requiring MySQL. The controller tests use `@WebMvcTest` and MockMvc to exercise the HTTP mapping and JSON response while mocking the service boundary.

## Review notes

- Reviewer:
- Review date:
- Feedback:
- Follow-up changes:
