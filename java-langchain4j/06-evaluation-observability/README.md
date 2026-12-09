# Evaluation and Observability

## Implementation
The evaluation endpoint reports latency and a non-empty heuristic. Add golden questions, groundedness/correctness scoring, retrieval recall, token/cost metrics, traces and human review.

## Run
From `java-langchain4j/`:
```bash
export OPENAI_API_KEY=your-key
mvn spring-boot:run
```
Service: `http://localhost:8081`; health: `/actuator/health`.
