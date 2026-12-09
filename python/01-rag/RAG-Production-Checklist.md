# RAG production checklist
- Preserve source, page, tenant and access-control metadata.
- Chunk by semantic boundaries; store chunk and document IDs.
- Use a persistent vector database and embedding model.
- Filter retrieval by tenant and user permissions before generation.
- Return citations and abstain when evidence is weak.
- Evaluate retrieval recall@k, groundedness and answer correctness.
