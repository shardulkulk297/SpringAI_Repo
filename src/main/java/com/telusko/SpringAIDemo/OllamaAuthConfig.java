package com.telusko.SpringAIDemo;
// src/main/java/com/example/config/OllamaHttpConfig.java

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestClientCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;



@Configuration
public class OllamaAuthConfig {

    @Value("${ollama.api.key}")
    private String apiKey;

    @Bean
    public RestClientCustomizer ollamaAuthCustomizer() {
        return builder -> builder.defaultHeader(
                "Authorization",
                "Bearer " + apiKey
        );
    }
}

