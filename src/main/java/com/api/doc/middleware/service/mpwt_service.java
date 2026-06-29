package com.api.doc.middleware.service;

import com.api.doc.middleware.config.rest_client_config;
import com.api.doc.middleware.properties.mpwt_mini_app;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class mpwt_service {
    private final RestClient restClient;
    private final mpwt_mini_app properties;

    public mpwt_service(rest_client_config restClientConfig, mpwt_mini_app properties) {
        this.restClient = restClientConfig.restClient();
        this.properties = properties;
    }

    public String generateLink(String body) {
        // base-url already includes /mini-app/acleda
        String url = properties.baseUrl() + "/generate-link";

        return restClient.post()
                .uri(url)
                .header(HttpHeaders.AUTHORIZATION, properties.authToken())
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(String.class);
    }

    public String uploadAttachment(MultipartFile file, String type, String bankRef) throws IOException, IOException {
        String url = properties.baseUrl() + "/attachment/upload";

        String filename    = file.getOriginalFilename() != null ? file.getOriginalFilename() : "upload";
        String contentType = file.getContentType()     != null ? file.getContentType()      : "application/octet-stream";
        byte[] fileBytes   = file.getBytes();

        ByteArrayResource fileResource = new ByteArrayResource(fileBytes) {
            @Override
            public String getFilename() { return filename; }
        };

        HttpHeaders fileHeaders = new HttpHeaders();
        fileHeaders.setContentType(MediaType.parseMediaType(contentType));
        HttpEntity<ByteArrayResource> filePart = new HttpEntity<>(fileResource, fileHeaders);

        MultiValueMap<String, Object> formData = new LinkedMultiValueMap<>();
        formData.add("type",     type);
        formData.add("bank_ref", bankRef);
        formData.add("file",     filePart);

        return restClient.post()
                .uri(url)
                .header(HttpHeaders.AUTHORIZATION, properties.authToken())
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .body(formData)
                .retrieve()
                .body(String.class);
    }

    // Base64 string → JSON body
    public String uploadAttachmentBase64(String base64File, String type, String bankRef) {
        String url = properties.baseUrl() + "/attachment/upload";

        String jsonBody = String.format(
                "{\"file\":\"%s\",\"type\":\"%s\",\"bank_ref\":\"%s\"}",
                base64File, type, bankRef
        );

        return restClient.post()
                .uri(url)
                .header(HttpHeaders.AUTHORIZATION, properties.authToken())
                .contentType(MediaType.APPLICATION_JSON)
                .body(jsonBody)
                .retrieve()
                .body(String.class);
    }
}