# AI system design

## Flow
The `/api/system-design/components` endpoint exposes the core logical components.

## Implementation
Use an API gateway, orchestration service, model gateway, retrieval service, policy layer, async queue, durable storage and telemetry. Separate synchronous chat from long-running ingestion.

## Try it
Start the API with `uvicorn app.main:app --reload`, then open:
`http://localhost:8000/api/system-design/components`

For POST endpoints, use the request schema shown in `/docs`.
