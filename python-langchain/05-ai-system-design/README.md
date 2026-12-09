# AI System Design

## Implementation
The components endpoint maps API, orchestration, model gateway, retrieval, policy, telemetry and persistence. Split long-running ingestion into a durable asynchronous worker.

## Run
From `python-langchain/`:
```bash
python -m venv .venv
pip install -e ".[dev]"
export OPENAI_API_KEY=your-key
uvicorn app.main:app --reload --port 8002
```
API docs: `http://localhost:8002/docs`.
