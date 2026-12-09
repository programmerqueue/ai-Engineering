# Deployment and operations

## Flow
A Python 3.12 Docker image runs the FastAPI service. `/health` is a health endpoint.

## Implementation
Use Kubernetes readiness/liveness probes, non-root containers, resource requests/limits, secret manager integration, autoscaling, CI scanning and rollback strategy.

## Try it
Start the API with `uvicorn app.main:app --reload`, then open:
`http://localhost:8000/api/operations/status`

For POST endpoints, use the request schema shown in `/docs`.
