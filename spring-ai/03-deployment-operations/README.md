# Deployment and operations

## Flow
The Dockerfile builds a Java 21 image. Actuator exposes health and Prometheus metrics.

## Implementation
Set secrets through environment variables or a secret manager. Add readiness/liveness probes, resource limits, autoscaling, graceful shutdown and CI image scanning.

## Try it
```bash
curl -X POST http://localhost:8080/api/security/check \
  -H "Content-Type: application/json" \
  -d '{"text":"Explain how RAG works"}'
```

See `src/main/java/com/example/ai` for the shared runnable implementation.
