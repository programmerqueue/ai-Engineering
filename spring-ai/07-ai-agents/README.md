# AI agents

## Flow
The `/api/agents/research` endpoint demonstrates a bounded agent-style flow with a single read-only knowledge lookup.

## Implementation
For production, use Spring AI tool calling with explicit `@Tool` methods, authorization checks, argument validation, timeouts, max tool calls and human approval for side effects.

## Try it
```bash
curl -X POST http://localhost:8080/api/agents/research \
  -H "Content-Type: application/json" \
  -d '{"question":"Explain how RAG works"}'
```

See `src/main/java/com/example/ai` for the shared runnable implementation.
