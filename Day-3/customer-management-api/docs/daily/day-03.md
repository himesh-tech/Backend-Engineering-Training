# Day 3 Learning Log - Customer Management API

**Author:** Himesh Reddy  
**Topic:** Spring Core and REST service skeleton

## Learning objectives
- Understand IoC and Spring-managed beans.
- Use constructor injection instead of field injection.
- Separate controller, service, and repository responsibilities.
- Use request and response DTOs.
- Configure the application with application.properties.
- Implement customer CRUD endpoints and document them with OpenAPI.

## Implementation
Created a Spring Boot API with an in-memory repository. The controller delegates to the service, and the service uses the repository. Request and response records keep the API contract separate from the internal model.

## Self-review
- [ ] All dependencies use constructor injection.
- [ ] Controller contains HTTP mapping logic, not storage logic.
- [ ] Service contains business operations.
- [ ] Repository owns in-memory data access.
- [ ] HTTP success and not-found status codes are appropriate.
- [ ] All automated tests pass locally.
- [ ] POST, GET, PUT, DELETE, and Swagger UI verified locally.

## Retrieval practice
1. What problem does IoC solve?
2. What is a Spring bean?
3. Why prefer constructor injection?
4. What responsibility belongs in a service layer?
5. Why use request and response DTOs?

**Quiz score:** To be completed  
**Commit / PR:** Add after publishing  
**CI evidence:** Add after workflow execution  
**Blockers:** Complete after local verification  
**Next step:** Review the implementation, run tests, and verify each endpoint.
