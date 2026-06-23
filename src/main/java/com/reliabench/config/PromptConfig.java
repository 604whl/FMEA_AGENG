package com.reliabench.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Configuration
public class PromptConfig {

    @Bean
    public String fmeaSystemPrompt() throws IOException {

        ClassPathResource resource =
                new ClassPathResource("prompts/system/fmea-system.st");

        return new String(
                resource.getInputStream().readAllBytes(),
                StandardCharsets.UTF_8
        );
    }

}