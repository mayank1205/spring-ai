package com.mayank.springai.config;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mayank.springai.tools.TimeTools;

@Configuration 
public class TimeChatClientConfig {
    
    @Bean("timeChatClient")
    public ChatClient timeChatClient(
        ChatClient.Builder chatClientBuilder, 
        ChatMemory chatMemory,
        TimeTools timeTools
    ) {
        Advisor memoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory).build();
        return chatClientBuilder
                    .defaultTools(timeTools)
                    .defaultAdvisors(List.of(
                        memoryAdvisor
                    ))
                    .build();
    }
}
