package com.reliabench.controller;

import com.reliabench.tool.FmeaAnalysisTool;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatClient chatClient;

    private final FmeaAnalysisTool fmeaAnalysisTool;
    @GetMapping
    public String chat(String message) {

        return chatClient.prompt()
                .user(message)
                .tools(fmeaAnalysisTool)
                .call()
                .content();

    }
}