package com.reliabench.config;

import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Advisor配置类
 *
 * 用于配置Spring AI执行链中的Advisor。
 *
 * 后续会继续增加：
 * 1.MessageChatMemoryAdvisor
 * 2.QuestionAnswerAdvisor
 * 3.VectorStoreChatMemoryAdvisor
 *
 * @author wang
 */
@Configuration
public class AdvisorConfig {

    /**
     * 日志Advisor
     *
     * 用于打印请求和响应内容，
     * 方便调试大模型调用过程。
     *
     * @return SimpleLoggerAdvisor
     */
    @Bean
    public SimpleLoggerAdvisor simpleLoggerAdvisor() {
        return new SimpleLoggerAdvisor();
    }

}