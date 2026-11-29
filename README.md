# product-service

A small Java 21 + Spring Boot REST microservice for practising GitHub pull requests and code review.

Requires JDK 21 and Maven 3.9+.
Data is held in memory; no database is required.

## Commands

| Task | Windows (PowerShell) | macOS / Linux |
|---|---|---|
| Build and test | `mvn clean verify` | `mvn clean verify` |
| Run | `mvn spring-boot:run` | `mvn spring-boot:run` |

## Endpoints

- `GET http://localhost:8080/api/products`
- `GET http://localhost:8080/api/products/{id}`

## Review agent

`.github/agents/code-reviewer.agent.md` defines the VS Code review agent.
`.github/copilot-instructions.md` holds repository review guidelines for Copilot.
