# Agent safety checklist
- Expose only allow-listed tools.
- Validate tool arguments and authorize every resource access.
- Limit tool calls, wall-clock time and output size.
- Never let model text directly execute SQL, shell commands or arbitrary URLs.
- Require human approval for irreversible actions.
