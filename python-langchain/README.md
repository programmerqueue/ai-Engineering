# Python + LangChain

This project uses the official Python LangChain ecosystem with FastAPI. LangChain4j is Java-only; Python LangChain is its conceptual counterpart, not a port with the same API.

## Setup
```bash
python -m venv .venv
# Windows: .venv\\Scripts\\activate
# macOS/Linux: source .venv/bin/activate
pip install -e ".[dev]"
cp .env.example .env
# Set OPENAI_API_KEY in .env
uvicorn app.main:app --reload --port 8002
```
Docs: `http://localhost:8002/docs`; health: `/health`.

RAG uses a tiny demo retriever; configure embeddings and a persistent vector store before production. The agent exposes only a read-only demo tool.
