# Python AI implementation

**Stack:** Python 3.12, FastAPI, Pydantic 2, OpenAI SDK.

## Setup
```bash
python -m venv .venv
# Windows: .venv\Scripts\activate
# macOS/Linux: source .venv/bin/activate
pip install -e ".[dev]"
cp .env.example .env
# Add your key to .env
uvicorn app.main:app --reload
```
OpenAPI docs: `http://localhost:8000/docs`; health: `/health`.

## Eight implementation areas
Each `NN-*` folder contains a focused README and design checklist. Shared runnable endpoints are in `app/`.

## Run tests / lint
```bash
pytest
ruff check .
```
The starter RAG retriever uses a tiny keyword-ranked corpus so it runs without an external vector DB. Upgrade to pgvector, Qdrant, Weaviate or another persistent vector store for real workloads.
