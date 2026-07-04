package com.reliabench.config;

import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Chat Memory配置
 *
 * 第一阶段使用内存存储。
 *
 * 后续升级：
 * PostgreSQL
 * Redis
 * VectorStore
 *
 * @author wang
 */
@Configuration
public class MemoryConfig {

    /**
     * 聊天记录仓储
     *
     * @return ChatMemoryRepository
     */
    @Bean
    public ChatMemoryRepository chatMemoryRepository() {
        return new InMemoryChatMemoryRepository();
    }

    /**
     * 内存聊天记录
     *
     * @param repository 聊天记录仓储
     * @return ChatMemory
     */
    @Bean
    public ChatMemory chatMemory(ChatMemoryRepository repository) {
        return MessageWindowChatMemory.builder()
            .chatMemoryRepository(repository)
            .build();
    }

    /**
     * 消息聊天记忆Advisor
     *
     * @param chatMemory 聊天记录存储
     * @return MessageChatMemoryAdvisor
     */
    @Bean
    public MessageChatMemoryAdvisor messageChatMemoryAdvisor(ChatMemory chatMemory) {
        return MessageChatMemoryAdvisor.builder(chatMemory).build();
    }

}