# RAG production upgrade
1. Load PDF/HTML/CSV with DocumentReader.
2. Normalize metadata and split into semantic chunks.
3. Generate embeddings and upsert into pgvector.
4. Retrieve top-k with similarity threshold and tenant filter.
5. Optionally rerank; cite source metadata in the answer.
6. Refuse when evidence is insufficient; measure recall@k and groundedness.
