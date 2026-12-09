# Large Language Models

## Implementation
`/api/llm/chat` composes ChatPromptTemplate, ChatOpenAI and StrOutputParser. Explore structured output, streaming, prompt versioning, model routing and chat history.

## Run
From `python-langchain/`:
```bash
python -m venv .venv
pip install -e ".[dev]"
export OPENAI_API_KEY=your-key
uvicorn app.main:app --reload --port 8002
```
API docs: `http://localhost:8002/docs`.
