# Deployment and Operations

## Implementation
The Dockerfile packages Python 3.12 and FastAPI. Add health/readiness probes, non-root execution, secret management, resource controls, autoscaling and CI dependency scanning.

## Run
From `python-langchain/`:
```bash
python -m venv .venv
pip install -e ".[dev]"
export OPENAI_API_KEY=your-key
uvicorn app.main:app --reload --port 8002
```
API docs: `http://localhost:8002/docs`.
