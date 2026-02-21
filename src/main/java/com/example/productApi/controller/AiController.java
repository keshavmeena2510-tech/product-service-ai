package com.example.productApi.controller;

import com.example.productApi.service.GeminiService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AiController {
    private final GeminiService geminiservice;

    public AiController(GeminiService geminiservice)
    {
        this.geminiservice=geminiservice;
    }
    @PostMapping
    public String askAi(@RequestBody String prompt)
    {
return geminiservice.generateContent(prompt);
    }
}
