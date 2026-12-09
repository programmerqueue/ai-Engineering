# Deployment and Operations

## Implementation
The Dockerfile builds a Java 21 image; Actuator exposes health and metrics. Add readiness probes, resource limits, secret-manager integration, autoscaling and CI scanning.

## Run
From `java-langchain4j/`:
```bash
export OPENAI_API_KEY=your-key
mvn spring-boot:run
```
Service: `http://localhost:8081`; health: `/actuator/health`.
