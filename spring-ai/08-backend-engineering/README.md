# Backend engineering

## Flow
The REST controller uses request records and Jakarta validation.

## Implementation
Add DTOs, centralized `@ControllerAdvice`, idempotency keys, retries with backoff, circuit breakers, request correlation IDs, OpenAPI, and integration tests.

## Try it
```bash
curl -X POST http://localhost:8080/api/security/check \
  -H "Content-Type: application/json" \
  -d '{"text":"Explain how RAG works"}'
```

See `src/main/java/com/example/ai` for the shared runnable implementation.
