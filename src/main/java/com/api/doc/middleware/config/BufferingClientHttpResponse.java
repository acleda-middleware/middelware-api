//package com.api.doc.middleware.config;
//
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpStatusCode;
//import org.springframework.http.client.ClientHttpResponse;
//
//import java.io.ByteArrayInputStream;
//import java.io.IOException;
//import java.io.InputStream;
//
//public class BufferingClientHttpResponse implements ClientHttpResponse {
//
//    private final ClientHttpResponse original;
//    private final byte[] body;
//
//    public BufferingClientHttpResponse(ClientHttpResponse original, byte[] body) {
//        this.original = original;
//        this.body     = body;
//    }
//
//    @Override
//    public InputStream getBody() {
//        return new ByteArrayInputStream(body);
//    }
//
//    @Override
//    public HttpHeaders getHeaders() {
//        return original.getHeaders();
//    }
//
//    @Override
//    public HttpStatusCode getStatusCode() throws IOException {
//        return original.getStatusCode();
//    }
//
//    @Override
//    public String getStatusText() throws IOException {
//        return original.getStatusText();
//    }
//
//    @Override
//    public void close() {
//        original.close();
//    }
//}