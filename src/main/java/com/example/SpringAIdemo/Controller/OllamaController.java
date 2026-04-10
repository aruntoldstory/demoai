package com.example.SpringAIdemo.Controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ollama")
@CrossOrigin(origins = "*")
public class OllamaController {

    @Autowired
    private ChatClient chatClient;

    @GetMapping("/msg/{input}")
    public ResponseEntity<String> getMessage(@PathVariable String input) {
        String response = chatClient.prompt(input).call().content();
        return ResponseEntity.ok(response+"AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
    }
}