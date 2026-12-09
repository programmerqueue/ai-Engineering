package com.example.lc4j.config;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.chat.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class AiConfig {
 @Bean ChatModel chatModel() {
  String key = System.getenv("OPENAI_API_KEY");
  if (key == null || key.isBlank()) throw new IllegalStateException("Set OPENAI_API_KEY");
  return OpenAiChatModel.builder().apiKey(key)
    .modelName(System.getenv().getOrDefault("OPENAI_MODEL", "gpt-4.1-mini"))
    .timeout(java.time.Duration.ofSeconds(30)).build();
 }
}
