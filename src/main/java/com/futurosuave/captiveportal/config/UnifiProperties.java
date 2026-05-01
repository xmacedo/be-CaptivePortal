package com.futurosuave.captiveportal.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "unifi")
public record UnifiProperties(
        String baseUrl,
        String username,
        String password,
        String site,
        Integer authorizeMinutes) {
}