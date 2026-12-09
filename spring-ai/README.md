# Spring AI implementation

**Stack:** Java 21, Spring Boot 4.2.0, Spring AI 2.1.0, Maven.

Spring AI 2.1.x is aligned with Spring Boot 4.2.x. If your enterprise environment is standardized on Spring Boot 3.5, use the Spring AI 1.1.x line instead and adjust the dependency BOM.

## Run
```bash
cp .env.example .env
export $(grep -v '^#' .env | xargs) # Linux/macOS; set variables separately on Windows
mvn spring-boot:run
```
API: `http://localhost:8080`, health: `/actuator/health`.

## Eight implementation areas
Each `NN-*` folder contains its own README, design notes, and a Java reference implementation. Shared application wiring is under `src/main/java`.

## Notes
- RAG example uses a simple in-memory document retriever to keep the first run easy. Replace it with the included pgvector starter and a persistent vector store for production.
- API keys are read from environment variables. Do not put secrets in `application.yml`.
- Build with `mvn test`; provider calls require a valid API key.
