# Review guidelines for this repository

This is a Java 21, Spring Boot microservice built with Maven.

When reviewing code:
- Flag double or float used for money; require BigDecimal with explicit scale and rounding.
- Require input validation. Invalid input must return HTTP 400; missing data must return 404.
- Keep controllers thin and put business logic in services.
- Require constructor injection in production code.
- Require JUnit 5 tests for new behaviour, including boundary and invalid input.
- Flag secrets in code and sensitive data in logs.
- Explain findings in simple language for a developer who knows .NET.
