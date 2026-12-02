package com.mayank.springai.controller;

import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.ai.converter.MapOutputConverter;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mayank.springai.model.CountryCities;

@RestController 
@RequestMapping ("/api")
public class StructuredOutputController {
    ChatClient chatClient;

    public StructuredOutputController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.defaultAdvisors(List.of(new SimpleLoggerAdvisor())).build();
    }

    @GetMapping("/chat-bean")
    public ResponseEntity<CountryCities> chatBean(@RequestParam("message") String message) {
        CountryCities countryCities = chatClient.prompt().user(message).call().entity(new BeanOutputConverter<>(CountryCities.class));
        return ResponseEntity.ok(countryCities);
        // return chatClient.prompt().user(message).call().content();
    }

    @GetMapping("/chat-list")
    public ResponseEntity<List<String>> chatList(@RequestParam("message") String message) {
        List<String> countryCities = chatClient.prompt().user(message).call().entity(new ListOutputConverter());
        return ResponseEntity.ok(countryCities);
        // return chatClient.prompt().user(message).call().content();
    }

    @GetMapping("/chat-bean-list")
    public ResponseEntity<List<CountryCities>> chatBeanList(@RequestParam("message") String message) {
        List<CountryCities> countryCities = chatClient.prompt().user(message).call().entity(new ParameterizedTypeReference<List<CountryCities>>() {});
        return ResponseEntity.ok(countryCities);
        // return chatClient.prompt().user(message).call().content();
    }

    @GetMapping("/chat-map")
    public ResponseEntity<Map<String, Object>> chatMap(@RequestParam("message") String message) {
        Map<String, Object> countryCities = chatClient.prompt().user(message).call().entity(new MapOutputConverter());
        return ResponseEntity.ok(countryCities);
        // return chatClient.prompt().user(message).call().content();
    }
}
