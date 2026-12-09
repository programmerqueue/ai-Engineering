# AI agents

## Flow
The `/api/agents/research` endpoint demonstrates a bounded one-tool agent flow.

## Implementation
Use allow-listed tools, typed schemas, per-tool authorization, max iterations, timeouts, budget limits and approval gates. Never execute model-generated shell or SQL directly.

## Try it
Start the API with `uvicorn app.main:app --reload`, then open:
`http://localhost:8000/api/agents/research`

For POST endpoints, use the request schema shown in `/docs`.
