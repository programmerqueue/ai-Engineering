# Large Language Models

## Implementation
`ChatModel` is configured once and wrapped by LangChain4j AI Services. Extend with structured outputs, chat memory, streaming, model routing and provider options.

## Run
From `java-langchain4j/`:
```bash
export OPENAI_API_KEY=your-key
mvn spring-boot:run
```
Service: `http://localhost:8081`; health: `/actuator/health`.
