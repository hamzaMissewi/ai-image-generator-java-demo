package com.hamza.chatbot_ai_image_generator.controller;

import com.hamza.chatbot_ai_image_generator.service.ChatService;
import com.hamza.chatbot_ai_image_generator.service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @Autowired
    private ImageService imageService;

    @PostMapping("/chat")
    public ResponseEntity<Map<String, Object>> chat(@RequestBody Map<String, String> request) {
        try {
            String message = request.get("message");
            if (message == null || message.trim().isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of(
                    "error", "Message is required"
                ));
            }

            String response = chatService.generateResponse(message);
            return ResponseEntity.ok(Map.of(
                "response", response,
                "timestamp", System.currentTimeMillis()
            ));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of(
                "error", "Failed to generate response: " + e.getMessage()
            ));
        }
    }

    @PostMapping("/image")
    public ResponseEntity<Map<String, Object>> generateImage(@RequestBody Map<String, String> request) {
        try {
            String prompt = request.get("prompt");
            if (prompt == null || prompt.trim().isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of(
                    "error", "Prompt is required"
                ));
            }

            String imageUrl = imageService.generateImage(prompt);
            return ResponseEntity.ok(Map.of(
                "imageUrl", imageUrl,
                "prompt", prompt,
                "timestamp", System.currentTimeMillis()
            ));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of(
                "error", "Failed to generate image: " + e.getMessage()
            ));
        }
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of(
            "status", "UP",
            "service", "Chatbot AI Image Generator"
        ));
    }
}
