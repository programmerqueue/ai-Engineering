# LLMs

## Flow
The `/api/llm/chat` endpoint calls a configurable OpenAI-compatible chat model.

## Implementation
Explore system/user prompts, temperature, token limits, structured output, streaming, provider abstraction and fallback models. Keep prompts versioned and tested.

## Try it
Start the API with `uvicorn app.main:app --reload`, then open:
`http://localhost:8000/api/llm/chat`

For POST endpoints, use the request schema shown in `/docs`.
