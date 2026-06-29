package com.api.doc.middleware.config;

import com.api.doc.middleware.properties.mpwt_mini_app;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class rest_client_config {
    private final mpwt_mini_app properties;

    public rest_client_config(mpwt_mini_app properties) {
        this.properties = properties;
    }

    @Bean
    public RestClient restClient() {
        return RestClient.builder()
                .defaultHeader("Authorization", properties.authToken())
                .requestFactory(new BufferingClientHttpRequestFactory(new SimpleClientHttpRequestFactory()))
                .requestInterceptor(new RestClientLoggingInterceptor())
                .build();
    }

}
