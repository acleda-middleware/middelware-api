package com.api.doc.middleware.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
public class RequestResponseLoggingFilter extends OncePerRequestFilter {
    private static final Logger log = LoggerFactory.getLogger(RequestResponseLoggingFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        ContentCachingRequestWrapper wrappedRequest = new ContentCachingRequestWrapper(request, 1024);
        ContentCachingResponseWrapper wrappedResponse = new ContentCachingResponseWrapper(response);

        log.info("IN_RE -> {} {}", wrappedRequest.getMethod(), wrappedRequest.getRequestURI());

        filterChain.doFilter(wrappedRequest, wrappedResponse);

        // Request body
        String reqBody = new String(wrappedRequest.getContentAsByteArray(), StandardCharsets.UTF_8);
        if (!reqBody.isEmpty()) {
            log.info("IN_RE Body -> {}", reqBody);
        }

        // Response body
        String respBody = new String(wrappedResponse.getContentAsByteArray(), StandardCharsets.UTF_8);
        log.info("IN_RES -> Status {}", wrappedResponse.getStatus());

        log.info("IN_RES Body -> {}", respBody);


        // Flush cached body back to client
        wrappedResponse.copyBodyToResponse();
    }
}