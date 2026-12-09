# RAG pipeline

## Flow
Ingestion → chunking → embeddings → vector store → similarity retrieval → grounded generation.

## Implementation
Use `QuestionAnswerAdvisor` or `RetrievalAugmentationAdvisor` with a persistent `VectorStore`. The shared `/api/rag/ask` endpoint demonstrates grounding with a tiny in-memory corpus.

## Try it
```bash
curl -X POST http://localhost:8080/api/rag/ask \
  -H "Content-Type: application/json" \
  -d '{"question":"Explain how RAG works"}'
```

See `src/main/java/com/example/ai` for the shared runnable implementation.
