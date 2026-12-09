# Retrieval-Augmented Generation

## Implementation
`/api/rag/ask` grounds answers in retrieved demo documents. Replace the tiny retriever with document loaders, recursive splitting, embeddings and a persistent vector store.

## Run
From `python-langchain/`:
```bash
python -m venv .venv
pip install -e ".[dev]"
export OPENAI_API_KEY=your-key
uvicorn app.main:app --reload --port 8002
```
API docs: `http://localhost:8002/docs`.
