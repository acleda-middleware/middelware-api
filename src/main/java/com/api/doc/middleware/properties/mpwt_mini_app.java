package com.api.doc.middleware.properties;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "api.mpwt")
public record mpwt_mini_app(
        @JsonProperty("base-url")
        String baseUrl,
        @JsonProperty("auth-token")
        String authToken
) {
}
