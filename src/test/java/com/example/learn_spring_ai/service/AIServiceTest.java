package com.example.learn_spring_ai.service;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class AIServiceTest {

    @Nested
    @SpringBootTest
    class AIServiceIntegrationTest {

        @Autowired
        private AIService aiService;

        @Test
        void getJokeFromOllama() {
            String response = aiService.getJoke("cats");

            System.out.println(response);
            assertNotNull(response);
            assertFalse(response.isBlank());
        }
    }
}
