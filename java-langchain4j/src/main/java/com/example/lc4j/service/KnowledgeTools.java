package com.example.lc4j.service;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;
@Component
public class KnowledgeTools {
 @Tool("Look up a short explanation of RAG in the local demo knowledge base")
 public String lookupRagConcept() {
  return "RAG retrieves relevant trusted documents and supplies them as context to an LLM.";
 }
 @Tool("Look up a short explanation of AI security in the local demo knowledge base")
 public String lookupSecurityConcept() {
  return "AI security includes input validation, prompt-injection defenses, access control and output validation.";
 }
}
