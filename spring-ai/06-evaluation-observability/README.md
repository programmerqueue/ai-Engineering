# Evaluation and observability

## Flow
The `/api/evaluation/run` endpoint returns a latency and basic response check. Actuator exposes metrics.

## Implementation
Build a golden test set with expected facts, retrieval relevance, groundedness and refusal cases. Track p50/p95 latency, token cost, error rate and user feedback.

## Try it
```bash
curl -X POST http://localhost:8080/api/evaluation/run \
  -H "Content-Type: application/json" \
  -d '{"text":"Explain how RAG works"}'
```

See `src/main/java/com/example/ai` for the shared runnable implementation.
