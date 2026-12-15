package com.example.learn_spring_ai.controller;

import com.example.learn_spring_ai.service.AIService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AiController {

    private final AIService aiService;

    @GetMapping("/joke")
    public String getJoke(@RequestParam String topic){
        return aiService.getJoke(topic);
    }

}
