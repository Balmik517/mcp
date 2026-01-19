package com.balmik.mcp.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class AiController {

    private final ChatClient openAiChatClient;
    private final ChatClient azureOpenAiChatClient;
    private final ChatClient huggingfaceAiChatClient;

    public AiController(@Qualifier("openAiChatClient") ChatClient openAiChatClient, @Qualifier("azureAiChatClient") ChatClient azureOpenAiChatClient, @Qualifier("huggingfaceAiChatClient") ChatClient huggingfaceAiChatClient) {
        this.openAiChatClient = openAiChatClient;
        this.azureOpenAiChatClient = azureOpenAiChatClient;
        this.huggingfaceAiChatClient = huggingfaceAiChatClient;
    }

    @PostMapping("/chat/openai")
    public ResponseEntity<?> getOpenAiResponse(@RequestParam("query") String query) {
        String response =  openAiChatClient.prompt(query).call().content();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/chat/groq")
    public ResponseEntity<?> getGroqAiResponse(@RequestParam("query") String query) {
        String response =  openAiChatClient.prompt(query).call().content();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/chat/azure")
    public ResponseEntity<?> getAzureAiResponse(@RequestParam("query") String query) {
        String response =  azureOpenAiChatClient.prompt(query).call().content();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/chat/huggingface")
    public ResponseEntity<?> getHuggingfaceAiResponse (@RequestParam("query") String query) {
        String response =  huggingfaceAiChatClient.prompt(query).call().content();
        return ResponseEntity.ok(response);
    }
}
