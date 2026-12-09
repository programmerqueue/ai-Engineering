# AI system design

## Flow
The `/api/system-design/components` endpoint lists a modular reference architecture.

## Implementation
Keep model access behind a gateway; isolate retrieval and policy; use a queue for long jobs; persist conversations and document metadata; apply tenant-aware access at every layer.

## Try it
```bash
curl -X POST http://localhost:8080/api/security/check \
  -H "Content-Type: application/json" \
  -d '{"text":"Explain how RAG works"}'
```

See `src/main/java/com/example/ai` for the shared runnable implementation.
