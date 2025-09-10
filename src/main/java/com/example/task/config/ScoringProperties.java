package com.example.task.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "scoring")
@Data
public class ScoringProperties {

    private String baseUrl = "http://localhost:8080";
    private String path = "/api/score";

}
