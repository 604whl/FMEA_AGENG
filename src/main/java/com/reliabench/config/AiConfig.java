package com.reliabench.config;

import com.reliabench.tool.FmeaAnalysisTool;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * AI配置类
 *
 * 统一配置：
 * 1.System Prompt
 * 2.Tool Calling
 * 3.Advisor链
 *
 * @author wang
 */
@Configuration
@RequiredArgsConstructor
public class AiConfig {

    /**
     * 系统Prompt
     */
    private final String fmeaSystemPrompt;

    /**
     * 日志Advisor
     */
    private final SimpleLoggerAdvisor simpleLoggerAdvisor;

    /**
     * FMEA分析工具
     */
    private final FmeaAnalysisTool fmeaAnalysisTool;

    /**
     * ChatClient
     *
     * 后续统一在这里扩展：
     * Memory
     * RAG
     * Workflow
     * Multi-Agent
     *
     * @param chatModel 大模型实例
     * @return ChatClient
     */
    @Bean
    public ChatClient chatClient(ChatModel chatModel) {

        return ChatClient.builder(chatModel)
                // 默认系统Prompt
                .defaultSystem(fmeaSystemPrompt)

                // 默认工具
                .defaultTools(fmeaAnalysisTool)

                // 默认Advisor
                .defaultAdvisors(simpleLoggerAdvisor)

                .build();

    }

}