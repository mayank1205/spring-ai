package com.mayank.springai.config;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.tool.execution.DefaultToolExecutionExceptionProcessor;
import org.springframework.ai.tool.execution.ToolExecutionExceptionProcessor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import com.mayank.springai.tools.TimeTools;

@Configuration 
public class HelpDeskChatClientConfig {

    @Value ("classpath:/prompt-templates/HelpDeskSystemPromptTemplate.st")
    Resource helpDeskSystemPromptTemplate;
    
    @Bean("helpDeskChatClient")
    public ChatClient helpDeskChatClient(
        ChatClient.Builder chatClientBuilder, 
        ChatMemory chatMemory,
        TimeTools timeTools
    ) {
        Advisor memoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory).build();
        return chatClientBuilder
                    .defaultSystem(helpDeskSystemPromptTemplate)
                    .defaultTools(timeTools)
                    .defaultAdvisors(List.of(
                        memoryAdvisor
                    ))
                    .build();
    }

    @Bean
    ToolExecutionExceptionProcessor toolExecutionExceptionProcessor() {
        return new DefaultToolExecutionExceptionProcessor(true);
    }
}
