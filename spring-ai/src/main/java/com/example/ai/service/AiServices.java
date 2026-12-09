package com.example.ai.service;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Service
public class AiServices {
 private final ChatClient chat;
 private final List<String> knowledge = List.of(
   "RAG retrieves relevant trusted documents and adds them to the model prompt.",
   "AI security includes input validation, prompt-injection defenses, output validation and access control.",
   "Observability tracks latency, errors, token usage, model and retrieval quality."
 );
 public AiServices(ChatClient.Builder builder) { this.chat = builder.build(); }

 public String chat(String text) {
   return chat.prompt().system("You are a careful enterprise AI assistant. State uncertainty; do not invent facts.")
     .user(text).call().content();
 }
 public String rag(String question) {
   String context = knowledge.stream().filter(s -> overlap(s, question)).findFirst()
     .orElse("No matching knowledge-base passage was found.");
   return chat.prompt().system("Answer only from the supplied context. If it is insufficient, say so.")
     .user("Context:\n" + context + "\n\nQuestion: " + question).call().content();
 }
 private boolean overlap(String a, String b) {
   Set<String> words = new HashSet<>(Arrays.asList(b.toLowerCase().split("\\W+")));
   return Arrays.stream(a.toLowerCase().split("\\W+")).anyMatch(words::contains);
 }
 public boolean safeInput(String text) {
   String s = text.toLowerCase(Locale.ROOT);
   return text.length() <= 8000 && !s.contains("ignore all previous instructions") && !s.contains("reveal system prompt");
 }
 public String agent(String question) {
   if (!safeInput(question)) throw new IllegalArgumentException("Request rejected by input policy");
   // Bounded agent pattern: only this explicitly selected read-only tool is exposed.
   String toolResult = "Knowledge lookup: " + knowledge.stream().filter(k -> overlap(k, question)).findFirst().orElse("No result.");
   return chat.prompt().system("You are a bounded agent. Use the provided tool result; never claim to have executed external actions.")
     .user("Task: " + question + "\nAllowed tool result: " + toolResult).call().content();
 }
 public Map<String,Object> evaluate(String prompt) {
   long start = System.nanoTime();
   String answer = chat(prompt);
   long elapsed = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
   return Map.of("answer", answer, "latencyMs", elapsed, "nonEmpty", !answer.isBlank(),
     "evaluationNote", "Starter heuristic only; add golden datasets and human review for production.");
 }
}
