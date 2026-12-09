# LLM integration

## Flow
The `/api/llm/chat` endpoint uses `ChatClient`, a system instruction, and a configurable model provider.

## Implementation
Try changing `OPENAI_CHAT_MODEL` and temperature in `application.yml`. Add streaming with `ChatClient.prompt().user(...).stream().content()` for server-sent events.

## Try it
```bash
curl -X POST http://localhost:8080/api/llm/chat \
  -H "Content-Type: application/json" \
  -d '{"text":"Explain how RAG works"}'
```

See `src/main/java/com/example/ai` for the shared runnable implementation.
