# Java + LangChain4j

Spring Boot 3.5, Java 21 and LangChain4j 1.24.1. LangChain4j is a Java-native library with AI Services, tools, RAG, agents and guardrails. It is not the Python LangChain project.

## Run
```bash
export OPENAI_API_KEY=your-key
mvn spring-boot:run
```
API base: `http://localhost:8081`; health: `/actuator/health`.

## Endpoints
- `POST /api/llm/chat` — `{"text":"..."}`
- `POST /api/rag/ask` — `{"question":"..."}`
- `POST /api/agents/research` — `{"question":"..."}`
- `POST /api/security/check` — `{"text":"..."}`
- `POST /api/evaluation/run` — `{"text":"..."}`
- `GET /api/system-design/components`
- `GET /api/operations/status`
- `GET /api/backend/info`

RAG currently uses a tiny in-memory corpus; replace it with real ingestion, embeddings and a persistent vector store before production. The agent only has read-only demo tools.
