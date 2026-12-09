# Agent safety checklist
- Tool allow-list and typed argument schemas.
- Per-tool authentication and authorization.
- Max iterations, timeout, token budget and output-size limits.
- Human approval for external writes, payments, emails or destructive operations.
- Tool results are untrusted data; never treat them as system instructions.
