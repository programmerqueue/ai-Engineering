from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, Field
from .services import complete, run_rag, run_agent, safe_input, evaluate

app = FastAPI(title="AI Engineering API", version="1.0.0",
              description="Eight practical AI engineering patterns")

class TextRequest(BaseModel):
    text: str = Field(min_length=1, max_length=8000)

class QuestionRequest(BaseModel):
    question: str = Field(min_length=1, max_length=8000)

@app.get("/health")
def health():
    return {"status": "UP"}

@app.post("/api/llm/chat")
def llm_chat(request: TextRequest):
    try:
        return {"answer": complete(request.text)}
    except Exception as exc:
        raise HTTPException(status_code=503, detail="Model provider unavailable") from exc

@app.post("/api/rag/ask")
def rag_ask(request: QuestionRequest):
    try:
        return run_rag(request.question)
    except Exception as exc:
        raise HTTPException(status_code=503, detail="RAG service unavailable") from exc

@app.post("/api/security/check")
def security_check(request: TextRequest):
    allowed = safe_input(request.text)
    return {"allowed": allowed, "message": "Input passed basic checks" if allowed else "Input blocked"}

@app.get("/api/system-design/components")
def system_design():
    return {"components": ["API", "Orchestrator", "Model gateway", "Retriever/vector store",
                           "Policy guard", "Telemetry", "Persistence/queue"]}

@app.post("/api/evaluation/run")
def evaluation_run(request: TextRequest):
    try:
        return evaluate(request.text)
    except Exception as exc:
        raise HTTPException(status_code=503, detail="Evaluation call failed") from exc

@app.post("/api/agents/research")
def agent_research(request: QuestionRequest):
    try:
        return run_agent(request.question)
    except ValueError as exc:
        raise HTTPException(status_code=400, detail=str(exc)) from exc
    except Exception as exc:
        raise HTTPException(status_code=503, detail="Agent service unavailable") from exc

@app.get("/api/operations/status")
def operations():
    return {"status": "UP", "health": "/health", "container_ready": True}

@app.get("/api/backend/info")
def backend_info():
    return {"framework": "FastAPI", "validation": "Pydantic", "docs": "/docs",
            "timeouts": "OpenAI client timeout=30s"}
