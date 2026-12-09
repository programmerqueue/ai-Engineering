# AI Agents

## Implementation
The `/api/agents/research` endpoint uses LangChain `create_agent` with one read-only lookup tool. Add iteration/time budgets, typed tool inputs, authorization and human approvals.

## Run
From `python-langchain/`:
```bash
python -m venv .venv
pip install -e ".[dev]"
export OPENAI_API_KEY=your-key
uvicorn app.main:app --reload --port 8002
```
API docs: `http://localhost:8002/docs`.
