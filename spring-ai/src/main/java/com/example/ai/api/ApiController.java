package com.example.ai.api;
import com.example.ai.service.AiServices;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
@Validated
public class ApiController {
 private final AiServices services;
 public ApiController(AiServices services) { this.services = services; }
 public record TextRequest(@NotBlank String text) {}
 public record AskRequest(@NotBlank String question) {}
 @PostMapping("/llm/chat") public Map<String,String> chat(@RequestBody TextRequest r) { return Map.of("answer", services.chat(r.text())); }
 @PostMapping("/rag/ask") public Map<String,String> rag(@RequestBody AskRequest r) { return Map.of("answer", services.rag(r.question())); }
 @PostMapping("/agents/research") public Map<String,String> agent(@RequestBody AskRequest r) { return Map.of("answer", services.agent(r.question())); }
 @PostMapping("/security/check") public Map<String,Object> security(@RequestBody TextRequest r) { return Map.of("allowed", services.safeInput(r.text()), "message", services.safeInput(r.text()) ? "Input passed basic checks" : "Input blocked by basic policy"); }
 @PostMapping("/evaluation/run") public Map<String,Object> evaluate(@RequestBody TextRequest r) { return services.evaluate(r.text()); }
 @GetMapping("/system-design/components") public Map<String,Object> design() { return Map.of("components", new String[]{"API Controller","Orchestration Service","Model Gateway (ChatClient)","Retriever / Vector Store","Policy Guard","Telemetry","Persistence / Queue"}); }
 @GetMapping("/operations/status") public Map<String,String> operations() { return Map.of("status","UP","deployment","container-ready","health","/actuator/health","metrics","/actuator/prometheus"); }
 @GetMapping("/backend/info") public Map<String,String> backend() { return Map.of("api","REST","validation","Jakarta Bean Validation","errors","Spring Boot exception handling","docs","Add springdoc-openapi for generated OpenAPI UI"); }
}
