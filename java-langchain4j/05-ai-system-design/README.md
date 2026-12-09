# AI System Design

## Implementation
The components endpoint outlines REST API → AI service → model/retriever/tools → telemetry/persistence. Separate ingestion from chat and use a queue for long-running workflows.

## Run
From `java-langchain4j/`:
```bash
export OPENAI_API_KEY=your-key
mvn spring-boot:run
```
Service: `http://localhost:8081`; health: `/actuator/health`.
