package com.hamza.chatbot_ai_image_generator.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ChatService {

    private final ChatClient chatClient;

    @Autowired
    public ChatService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String generateResponse(String message) {
        try {
            String template = """
                You are a helpful AI assistant. Please respond to the following message in a friendly and informative manner:
                
                User message: {message}
                
                Provide a helpful response:
                """;
            
            PromptTemplate promptTemplate = new PromptTemplate(template);
            Prompt prompt = promptTemplate.create(Map.of("message", message));
            
            return chatClient.call(prompt).getResult().getOutput().getContent();
        } catch (Exception e) {
            return "I apologize, but I'm having trouble processing your request right now. Please try again later. Error: " + e.getMessage();
        }
    }
}
