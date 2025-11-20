package com.example.gltest.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "gitlab")
@Getter
@Setter
public class GitLabConfig {
    private String url = "https://gitlab.com";
    private String accessToken;
}

