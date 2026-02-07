package com.hamza.chatbot_ai_image_generator.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Value("${spring.ai.openai.api-key:}")
    private String openaiApiKey;

    @Value("${spring.ai.google.genai.api-key:}")
    private String googleApiKey;

    @Bean
    public ChatClient chatClient() {
        // Try to use OpenAI first, then fallback to Google Gemini
        if (openaiApiKey != null && !openaiApiKey.isEmpty()) {
            OpenAiApi openAiApi = new OpenAiApi(openaiApiKey);
            OpenAiChatModel chatModel = new OpenAiChatModel(openAiApi);
            return ChatClient.builder(chatModel).build();
        } else {
            // Fallback to a simple chat client for demo purposes
            return ChatClient.builder().defaultSystem("You are a helpful AI assistant.").build();
        }
    }
}
