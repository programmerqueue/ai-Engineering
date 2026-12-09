# Evaluation and observability

## Flow
The `/api/evaluation/run` endpoint records latency and a basic non-empty check.

## Implementation
Create a golden dataset; measure answer correctness, groundedness, retrieval precision/recall, refusal quality, latency and cost. Add OpenTelemetry and Prometheus exporters.

## Try it
Start the API with `uvicorn app.main:app --reload`, then open:
`http://localhost:8000/api/evaluation/run`

For POST endpoints, use the request schema shown in `/docs`.
