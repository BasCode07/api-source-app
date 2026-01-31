package com.bascode.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bascode.service.ApiKeyService;

@RestController
@RequestMapping("/api/admin/keys")
public class ApiKeyManagementController {

    private final ApiKeyService apiKeyService;

    public ApiKeyManagementController(ApiKeyService apiKeyService) {
        this.apiKeyService = apiKeyService;
    }

    @PostMapping("/generate")
    public ResponseEntity<Map<String, String>> generate(@RequestParam String clientName) {
        String newKey = apiKeyService.createApiKey(clientName);
        
        Map<String, String> response = new HashMap<>();
        response.put("client", clientName);
        response.put("apiKey", newKey);
        response.put("notice", "Copy this key now. It will never be shown again.");
        
        return ResponseEntity.ok(response);
    }
}
