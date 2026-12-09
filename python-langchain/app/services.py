import os, time
from dotenv import load_dotenv
from langchain_openai import ChatOpenAI
from langchain_core.prompts import ChatPromptTemplate
from langchain_core.output_parsers import StrOutputParser
from langchain_core.documents import Document
from langchain.agents import create_agent

load_dotenv()
MODEL = os.getenv("OPENAI_MODEL", "gpt-4.1-mini")
KNOWLEDGE = [
    Document(page_content="RAG retrieves relevant trusted documents and supplies them as context to an LLM.", metadata={"source":"rag-basics"}),
    Document(page_content="AI security includes prompt-injection defense, tenant authorization and output validation.", metadata={"source":"security-basics"}),
    Document(page_content="Observability tracks latency, token usage, errors, retrieval quality and answer quality.", metadata={"source":"observability-basics"}),
]

def llm():
    if not os.getenv("OPENAI_API_KEY"):
        raise RuntimeError("OPENAI_API_KEY is not configured")
    return ChatOpenAI(model=MODEL, temperature=0.2, timeout=30, max_retries=2)

def chat(prompt: str) -> str:
    chain = ChatPromptTemplate.from_messages([
        ("system", "You are a careful enterprise AI assistant. State uncertainty."),
        ("human", "{question}")
    ]) | llm() | StrOutputParser()
    return chain.invoke({"question": prompt})

def rag(question: str):
    # Tiny keyword retriever for local demonstration; replace with a vector store in production.
    hits = [d for d in KNOWLEDGE if any(w in d.page_content.lower() for w in question.lower().split() if len(w)>3)]
    if not hits:
        return {"answer":"No matching knowledge source was found.", "sources":[]}
    context = "\\n".join(d.page_content for d in hits[:3])
    chain = ChatPromptTemplate.from_messages([
        ("system", "Answer only from context. If insufficient, say so."),
        ("human", "Context:\\n{context}\\nQuestion: {question}")
    ]) | llm() | StrOutputParser()
    return {"answer":chain.invoke({"context":context,"question":question}),
            "sources":[d.metadata["source"] for d in hits[:3]]}

def safe_input(text: str) -> bool:
    low=text.casefold()
    return len(text)<=8000 and "ignore all previous instructions" not in low and "reveal system prompt" not in low

def agent_run(task: str):
    if not safe_input(task):
        raise ValueError("Input blocked by basic policy")
    from langchain.tools import tool
    @tool
    def lookup_knowledge(query: str) -> str:
        """Search the local read-only demo knowledge base for AI engineering concepts."""
        found=[d.page_content for d in KNOWLEDGE if any(w in d.page_content.lower() for w in query.lower().split() if len(w)>3)]
        return "\\n".join(found[:3]) or "No relevant knowledge found."
    agent = create_agent(llm(), tools=[lookup_knowledge],
                         system_prompt="You are a bounded research agent. Use only the read-only lookup tool. Do not claim external actions.")
    result = agent.invoke({"messages":[{"role":"user","content":task}]})
    return {"answer":result["messages"][-1].content,"messages":len(result["messages"])}

def evaluate(prompt: str):
    start=time.perf_counter()
    answer=chat(prompt)
    return {"answer":answer,"latency_ms":round((time.perf_counter()-start)*1000,2),
            "non_empty":bool(answer.strip()),
            "note":"Starter heuristic only; create a golden set and add LangSmith tracing/evaluation."}
