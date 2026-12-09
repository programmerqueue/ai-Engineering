import time
from typing import Any
from openai import OpenAI
from .config import OPENAI_API_KEY, OPENAI_MODEL

KNOWLEDGE = [
    "RAG retrieves relevant trusted documents and adds them to the model prompt.",
    "AI security includes input validation, prompt-injection defenses, output validation and access control.",
    "Observability tracks latency, errors, token usage, model and retrieval quality.",
]

def client() -> OpenAI:
    if not OPENAI_API_KEY:
        raise RuntimeError("OPENAI_API_KEY is not configured")
    return OpenAI(api_key=OPENAI_API_KEY, timeout=30.0, max_retries=2)

def complete(prompt: str, system: str = "You are a careful enterprise AI assistant.") -> str:
    response = client().chat.completions.create(
        model=OPENAI_MODEL,
        messages=[{"role": "system", "content": system}, {"role": "user", "content": prompt}],
        temperature=0.2,
    )
    return response.choices[0].message.content or ""

def safe_input(text: str) -> bool:
    lowered = text.casefold()
    blocked = ("ignore all previous instructions", "reveal system prompt")
    return len(text) <= 8000 and not any(term in lowered for term in blocked)

def retrieve(question: str, top_k: int = 3) -> list[str]:
    terms = set(question.casefold().split())
    ranked = sorted(KNOWLEDGE, key=lambda doc: len(terms & set(doc.casefold().split())), reverse=True)
    return [doc for doc in ranked[:top_k] if terms & set(doc.casefold().split())]

def run_rag(question: str) -> dict[str, Any]:
    passages = retrieve(question)
    if not passages:
        return {"answer": "I don't have supporting information in the knowledge base.", "sources": []}
    context = "\n".join(f"- {p}" for p in passages)
    answer = complete(
        f"Context:\n{context}\n\nQuestion: {question}",
        "Answer only from the supplied context. If it is insufficient, say so.",
    )
    return {"answer": answer, "sources": passages}

def run_agent(task: str) -> dict[str, Any]:
    if not safe_input(task):
        raise ValueError("Request rejected by input policy")
    # Bounded agent: one read-only lookup tool and one model call; no arbitrary tool execution.
    tool_result = retrieve(task)
    answer = complete(
        f"Task: {task}\nAllowed read-only knowledge lookup result: {tool_result}",
        "You are a bounded agent. Use the supplied tool result. Never claim external actions were executed.",
    )
    return {"answer": answer, "tool_calls": 1, "tool_result": tool_result}

def evaluate(prompt: str) -> dict[str, Any]:
    started = time.perf_counter()
    answer = complete(prompt)
    return {
        "answer": answer,
        "latency_ms": round((time.perf_counter() - started) * 1000, 2),
        "non_empty": bool(answer.strip()),
        "evaluation_note": "Starter heuristic only; add golden datasets and human review.",
    }
