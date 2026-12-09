# Evaluation and Observability

## Implementation
The evaluation endpoint records latency and a simple non-empty signal. Add LangSmith traces, golden datasets, groundedness/correctness evaluators, token cost and retrieval metrics.

## Run
From `python-langchain/`:
```bash
python -m venv .venv
pip install -e ".[dev]"
export OPENAI_API_KEY=your-key
uvicorn app.main:app --reload --port 8002
```
API docs: `http://localhost:8002/docs`.
