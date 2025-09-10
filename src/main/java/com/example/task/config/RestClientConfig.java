package com.example.task.config;

import lombok.RequiredArgsConstructor;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;


@Configuration
@EnableConfigurationProperties(ScoringProperties.class)
@RequiredArgsConstructor
public class RestClientConfig {
    private final ScoringProperties props;


    @Bean
    public WebClient scoringWebClient() {
        return WebClient.builder()
                .baseUrl(props.getBaseUrl())
                .build();
    }
}