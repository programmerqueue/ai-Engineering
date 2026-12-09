# RAG

## Flow
Document ingestion → chunking → embeddings → vector index → top-k retrieval → grounded response.

## Implementation
The `/api/rag/ask` endpoint demonstrates retrieval and context-grounded generation over a tiny sample corpus. Replace `retrieve()` with a vector database and add source IDs, metadata filters and reranking.

## Try it
Start the API with `uvicorn app.main:app --reload`, then open:
`http://localhost:8000/api/rag/ask`

For POST endpoints, use the request schema shown in `/docs`.
