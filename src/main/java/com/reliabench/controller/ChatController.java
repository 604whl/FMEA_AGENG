package com.reliabench.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * AI对话控制器
 *
 * 对外提供聊天接口。
 *
 * @author wang
 */
@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {

    /**
     * ChatClient
     */
    private final ChatClient chatClient;

    /**
     * AI聊天接口
     *
     * @param message 用户输入
     * @return AI回复内容
     */
    @GetMapping
    public String chat(String message) {

        return chatClient.prompt()
                .user(message)
                .call()
                .content();

    }

}