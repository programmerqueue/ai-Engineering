package com.example.lc4j.service;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.TimeUnit;
@Service
public class AiService {
 interface Assistant {
  @SystemMessage("You are a careful enterprise AI assistant. Be clear about uncertainty.")
  String chat(@UserMessage String prompt);
 }
 interface GroundedAssistant {
  @SystemMessage("Answer only from the supplied context. If evidence is insufficient, say so.")
  String answer(@UserMessage String prompt);
 }
 interface ToolAssistant {
  @SystemMessage("Use only the supplied read-only knowledge tools. Never claim external actions.")
  String research(@UserMessage String task);
 }
 private final Assistant assistant;
 private final GroundedAssistant grounded;
 private final ToolAssistant agent;
 private final List<String> docs = List.of(
  "RAG retrieves relevant trusted documents and adds them to model context.",
  "LLM applications need prompt design, model selection, context windows and output validation.",
  "AI security includes prompt-injection defense, tenant authorization and secret management.",
  "Observability measures latency, token usage, errors, retrieval quality and answer quality."
 );
 public AiService(ChatModel model, KnowledgeTools tools) {
  assistant = AiServices.create(Assistant.class, model);
  grounded = AiServices.create(GroundedAssistant.class, model);
  agent = AiServices.builder(ToolAssistant.class).chatModel(model).tools(tools).build();
 }
 public String chat(String q) { return assistant.chat(q); }
 public String rag(String q) {
  String context = docs.stream().filter(d -> overlap(d,q)).findFirst().orElse("No relevant source found.");
  return grounded.answer("Context:\n" + context + "\nQuestion: " + q);
 }
 public String agent(String q) {
  if (!safe(q)) throw new IllegalArgumentException("Input blocked by policy");
  return agent.research(q);
 }
 public boolean safe(String s) {
  String x=s.toLowerCase(Locale.ROOT);
  return s.length() <= 8000 && !x.contains("ignore all previous instructions") && !x.contains("reveal system prompt");
 }
 private boolean overlap(String a,String b) {
  Set<String> w=new HashSet<>(Arrays.asList(b.toLowerCase().split("\\W+")));
  return Arrays.stream(a.toLowerCase().split("\\W+")).anyMatch(w::contains);
 }
 public Map<String,Object> evaluate(String q) {
  long t=System.nanoTime(); String a=chat(q);
  return Map.of("answer",a,"latencyMs",TimeUnit.NANOSECONDS.toMillis(System.nanoTime()-t),
   "nonEmpty",!a.isBlank(),"note","Starter heuristic; add a golden evaluation dataset.");
 }
}
