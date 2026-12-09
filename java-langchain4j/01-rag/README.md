# Retrieval-Augmented Generation

## Implementation
`/api/rag/ask` retrieves a relevant passage from a tiny demo corpus and uses a grounded AI Service. Upgrade to document loaders, chunking, embeddings and a persistent vector store.

## Run
From `java-langchain4j/`:
```bash
export OPENAI_API_KEY=your-key
mvn spring-boot:run
```
Service: `http://localhost:8081`; health: `/actuator/health`.
