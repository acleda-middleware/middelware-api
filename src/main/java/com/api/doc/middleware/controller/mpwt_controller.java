package com.api.doc.middleware.controller;

import com.api.doc.middleware.service.mpwt_service;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/mpwt-mini-app")
@Slf4j
public class mpwt_controller {
    private final mpwt_service service;
    private final ObjectMapper mapper = new ObjectMapper();

    public mpwt_controller(mpwt_service service) {
        this.service = service;
    }

    @PostMapping("/generate-link")
    public ResponseEntity<String> generateLink(@RequestBody String body) {
        String partnerResponse = service.generateLink(body);
        return ResponseEntity.ok(partnerResponse);
    }

    @PostMapping(
            value = "/attachment-file",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Object> uploadAttachmentFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("type") String type,
            @RequestParam("bank_ref") String bankRef) throws IOException {


        String partnerResponse = service.uploadAttachment(file, type, bankRef);
        Map<String, Object> json = mapper.readValue(partnerResponse, Map.class);
        return ResponseEntity.ok(json);
    }

    @PostMapping(
            value = "/attachment-file",
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> uploadAttachmentBase64(
            @RequestBody Map<String, Object> body) throws IOException {

        String base64File = (String) body.get("file");
        String type = (String) body.get("type");
        String bankRef = (String) body.get("bank_ref");

        if (base64File == null || type == null || bankRef == null) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status_code", 400,
                    "message", "Missing file, type, or bank_ref",
                    "success", false
            ));
        }

        String partnerResponse = service.uploadAttachmentBase64(base64File, type, bankRef);
        Map<String, Object> json = mapper.readValue(partnerResponse, Map.class);
        return ResponseEntity.ok(json);
    }
}