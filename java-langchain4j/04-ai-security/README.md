# AI Security

## Implementation
A basic input guard blocks a couple of suspicious patterns. This is not a complete defense: add identity, tenant-scoped retrieval, tool authorization, output validation, redaction and rate limits.

## Run
From `java-langchain4j/`:
```bash
export OPENAI_API_KEY=your-key
mvn spring-boot:run
```
Service: `http://localhost:8081`; health: `/actuator/health`.
