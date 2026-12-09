# AI security

## Flow
The `/api/security/check` endpoint demonstrates basic input length and prompt-injection phrase checks.

## Implementation
Treat this as a demo only. Add OAuth2/JWT, RBAC, tenant-isolated retrieval, PII redaction, output validation, rate limiting, audit trails and human approval for sensitive actions.

## Try it
Start the API with `uvicorn app.main:app --reload`, then open:
`http://localhost:8000/api/security/check`

For POST endpoints, use the request schema shown in `/docs`.
