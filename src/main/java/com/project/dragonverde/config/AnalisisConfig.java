package com.project.dragonverde.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "analisis")
public record AnalisisConfig(
        String baseUrl
) {
}
