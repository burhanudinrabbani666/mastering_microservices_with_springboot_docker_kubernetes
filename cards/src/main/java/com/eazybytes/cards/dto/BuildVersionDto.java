package com.eazybytes.cards.dto;

import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "build")
public record BuildVersionDto(
                Map<String, String> version) {
}