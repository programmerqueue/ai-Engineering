# AI security

## Flow
The `/api/security/check` endpoint applies a basic length and prompt-injection string check.

## Implementation
This is a teaching guard, not a complete defense. Enforce authentication, authorization, tenant-scoped retrieval, output schemas, rate limits, audit logging and secret redaction.

## Try it
```bash
curl -X POST http://localhost:8080/api/security/check \
  -H "Content-Type: application/json" \
  -d '{"text":"Explain how RAG works"}'
```

See `src/main/java/com/example/ai` for the shared runnable implementation.
