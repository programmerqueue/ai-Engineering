# Backend Engineering for AI Applications

## Implementation
The REST layer uses validated request records and service boundaries. Add centralized exception mapping, OpenAPI, correlation IDs, idempotency, retries, circuit breakers and integration tests.

## Run
From `java-langchain4j/`:
```bash
export OPENAI_API_KEY=your-key
mvn spring-boot:run
```
Service: `http://localhost:8081`; health: `/actuator/health`.
