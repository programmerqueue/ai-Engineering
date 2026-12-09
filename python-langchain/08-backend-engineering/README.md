# Backend Engineering for AI Applications

## Implementation
FastAPI and Pydantic provide typed API validation and error translation. Add service/repository boundaries, correlation IDs, retries, circuit breakers, idempotency and tests.

## Run
From `python-langchain/`:
```bash
python -m venv .venv
pip install -e ".[dev]"
export OPENAI_API_KEY=your-key
uvicorn app.main:app --reload --port 8002
```
API docs: `http://localhost:8002/docs`.
