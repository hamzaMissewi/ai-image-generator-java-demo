package com.hamza.chatbot_ai_image_generator.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.Map;

@Service
public class ImageService {

    @Value("${spring.ai.google.genai.api-key:}")
    private String googleApiKey;

    @Value("${spring.ai.mistralai.api-key:}")
    private String mistralApiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public String generateImage(String prompt) {
        try {
            // For demonstration, we'll use a placeholder image service
            // In production, you would integrate with actual image generation APIs
            // like DALL-E, Midjourney, or Google's Imagen
            
            if (googleApiKey != null && !googleApiKey.isEmpty()) {
                return generateWithGoogle(prompt);
            } else if (mistralApiKey != null && !mistralApiKey.isEmpty()) {
                return generateWithMistral(prompt);
            } else {
                // Fallback to a mock response for demo purposes
                return generateMockImage(prompt);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate image: " + e.getMessage(), e);
        }
    }

    private String generateWithGoogle(String prompt) {
        // Integration with Google Imagen API would go here
        // For now, return a placeholder
        return "https://picsum.photos/seed/" + prompt.hashCode() + "/512/512.jpg";
    }

    private String generateWithMistral(String prompt) {
        // Integration with Mistral's image generation would go here
        // For now, return a placeholder
        return "https://picsum.photos/seed/" + prompt.hashCode() + "/512/512.jpg";
    }

    private String generateMockImage(String prompt) {
        // Mock image generation for demo purposes
        String seed = String.valueOf(prompt.hashCode());
        return String.format("https://picsum.photos/seed/%s/512/512.jpg", seed);
    }
}
