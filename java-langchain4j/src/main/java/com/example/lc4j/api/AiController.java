package com.example.lc4j.api;
import com.example.lc4j.service.AiService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api") @Validated
public class AiController {
 public record TextRequest(@NotBlank @Size(max=8000) String text) {}
 public record QuestionRequest(@NotBlank @Size(max=8000) String question) {}
 private final AiService ai;
 public AiController(AiService ai) { this.ai=ai; }
 @PostMapping("/llm/chat") public Map<String,String> chat(@Valid @RequestBody TextRequest r) { return Map.of("answer",ai.chat(r.text())); }
 @PostMapping("/rag/ask") public Map<String,String> rag(@Valid @RequestBody QuestionRequest r) { return Map.of("answer",ai.rag(r.question())); }
 @PostMapping("/agents/research") public Map<String,String> agent(@Valid @RequestBody QuestionRequest r) { return Map.of("answer",ai.agent(r.question())); }
 @PostMapping("/security/check") public Map<String,Object> security(@Valid @RequestBody TextRequest r) { return Map.of("allowed",ai.safe(r.text())); }
 @PostMapping("/evaluation/run") public Map<String,Object> evaluation(@Valid @RequestBody TextRequest r) { return ai.evaluate(r.text()); }
 @GetMapping("/system-design/components") public Map<String,Object> design() { return Map.of("components",new String[]{"REST API","AI Service","ChatModel","Retriever","Tool boundary","Telemetry","Persistence"}); }
 @GetMapping("/operations/status") public Map<String,String> operations() { return Map.of("status","UP","health","/actuator/health","metrics","/actuator/prometheus"); }
 @GetMapping("/backend/info") public Map<String,String> backend() { return Map.of("framework","Spring Boot","validation","Jakarta Validation","model-library","LangChain4j AI Services"); }
}
