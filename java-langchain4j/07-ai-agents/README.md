# AI Agents

## Implementation
The agent AI Service has two allow-listed read-only Java tools. Add typed tool arguments, authorization, max tool calls, timeouts, budget caps and human approval for side effects.

## Run
From `java-langchain4j/`:
```bash
export OPENAI_API_KEY=your-key
mvn spring-boot:run
```
Service: `http://localhost:8081`; health: `/actuator/health`.
