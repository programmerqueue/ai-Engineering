# AI Security

## Implementation
A small input filter illustrates guardrails but is not a complete defense. Add OAuth/JWT, RBAC, tenant-aware retrieval, PII filtering, output schemas, tool permissions and rate limits.

## Run
From `python-langchain/`:
```bash
python -m venv .venv
pip install -e ".[dev]"
export OPENAI_API_KEY=your-key
uvicorn app.main:app --reload --port 8002
```
API docs: `http://localhost:8002/docs`.
