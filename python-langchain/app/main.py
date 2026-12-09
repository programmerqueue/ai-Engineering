from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, Field
from .services import chat, rag, safe_input, agent_run, evaluate

app=FastAPI(title="AI Engineering - Python LangChain",version="1.0.0",
 description="Eight AI engineering topics using LangChain Python")
class TextRequest(BaseModel):
    text: str=Field(min_length=1,max_length=8000)
class QuestionRequest(BaseModel):
    question: str=Field(min_length=1,max_length=8000)

@app.get("/health")
def health(): return {"status":"UP"}
@app.post("/api/llm/chat")
def llm_chat(r:TextRequest):
    try: return {"answer":chat(r.text)}
    except Exception as e: raise HTTPException(503,"Model provider unavailable") from e
@app.post("/api/rag/ask")
def rag_ask(r:QuestionRequest):
    try: return rag(r.question)
    except Exception as e: raise HTTPException(503,"RAG service unavailable") from e
@app.post("/api/security/check")
def security(r:TextRequest):
    ok=safe_input(r.text)
    return {"allowed":ok,"message":"Passed basic checks" if ok else "Blocked"}
@app.get("/api/system-design/components")
def system_design():
    return {"components":["API","Orchestrator","Model gateway","Retriever/vector store","Policy guard","Telemetry","Persistence and queue"]}
@app.post("/api/evaluation/run")
def evaluation(r:TextRequest):
    try: return evaluate(r.text)
    except Exception as e: raise HTTPException(503,"Evaluation failed") from e
@app.post("/api/agents/research")
def agents(r:QuestionRequest):
    try: return agent_run(r.question)
    except ValueError as e: raise HTTPException(400,str(e)) from e
    except Exception as e: raise HTTPException(503,"Agent unavailable") from e
@app.get("/api/operations/status")
def operations(): return {"status":"UP","health":"/health","docs":"/docs"}
@app.get("/api/backend/info")
def backend(): return {"framework":"FastAPI","orchestration":"LangChain","validation":"Pydantic","docs":"/docs"}
