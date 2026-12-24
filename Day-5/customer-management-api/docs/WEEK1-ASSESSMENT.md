# Week 1 – Practical Assessment

Complete the retrieval questions without AI or notes, then record the result.

## Five retrieval questions

1. What is the difference between a unit test and an integration test?
- Answer:A unit test checks one small part of the application, like a method or class, separately. An integration test checks whether different parts of the application work properly together.

2. What problem does Mockito solve when testing a service?
- Answer:Mockito helps us create fake objects so we don't have to depend on the actual database or other components while testing. This makes it easier to check whether the service logic is working correctly.

3. Explain the difference between `@Mock` and `@InjectMocks`.
- Answer:@Mock creates a fake object that we can use during testing. @InjectMocks creates the actual class we want to test and automatically provides the required mock objects to it.

4. How does MockMvc help test a Spring MVC controller?
- Answer:MockMvc allows us to test controller endpoints without starting the complete application or running a real server. We can send mock HTTP requests and check the response status and returned data.

5. What should you inspect in a Git diff before opening a Pull Request?
- Answer:We should check which files have changed and make sure only the required changes are included. We should also look for unwanted files, passwords, debugging code, unnecessary comments, and accidental changes before creating a Pull Request.

## Score and reflection

- Correct answers: ___ / 5
- Score: ___ %
- Topics I could explain clearly:
- Topics I need to revise:
- Tasks to repeat before moving on:
- Blockers:
- Next step:

## Submission evidence

- Feature branch: `day-05-junit-mockito-search`
- Pull Request: [Day 5 practical PR](https://github.com/himesh-tech/Backend-Engineering-Training/pull/5)
- Commit:
- Local Maven result:
- GitHub Actions run:
- Peer reviewer (if available):
- Self-review completed: Yes / No

Do not fill in a passing test result or score until you have completed the work yourself.
