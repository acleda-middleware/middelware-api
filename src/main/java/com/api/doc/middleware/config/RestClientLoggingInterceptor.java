package com.api.doc.middleware.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class RestClientLoggingInterceptor implements ClientHttpRequestInterceptor {
    private static final Logger log = LoggerFactory.getLogger(RestClientLoggingInterceptor.class);

    @Override
    public ClientHttpResponse intercept(HttpRequest request, byte[] body,
                                        ClientHttpRequestExecution execution) throws IOException {
        log.info("OUT_REQ -> {} {}", request.getMethod(), request.getURI());
        if (body.length > 0) {
            log.info("OUT_REQ Body -> {}", new String(body, StandardCharsets.UTF_8));
        }

        ClientHttpResponse response = execution.execute(request, body);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        response.getBody().transferTo(baos);
        String respBody = baos.toString(StandardCharsets.UTF_8);

        log.info("OUT_RES Status -> {}", response.getStatusCode());
        if (!respBody.isEmpty()) {
            log.info("OUT_RES Body -> {}", respBody);
        }

        return response;
    }
}

