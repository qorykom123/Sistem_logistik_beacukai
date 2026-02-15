package com.nadella.beacukai.controller;

import com.nadella.beacukai.service.ChatbotService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Map;


@RestController
@RequestMapping("/chatbot")
public class ChatbotController {

    @Autowired
    private ChatbotService chatbotService;

    @PostMapping("/ask")
    public String ask(@RequestBody Map<String, String> payload) {
        return chatbotService.ask(payload.get("question"));
    }
}
