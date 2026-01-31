package com.bascode.service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.Optional;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bascode.exception.DuplicateClientException;
import com.bascode.model.ApiKeyEntity;
import com.bascode.repository.ApiKeyRepository;

@Service
public class ApiKeyService {
    private final ApiKeyRepository repository;
    private final PasswordEncoder encoder;
    private final SecureRandom secureRandom = new SecureRandom();

    public ApiKeyService(ApiKeyRepository repository,
    		PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    @Transactional
    public String createApiKey(String clientName) {
    	
    	// 1. Check if the client already has a key
        Optional<ApiKeyEntity> existingKey = repository.findByClientName(clientName);
        
        if (existingKey.isPresent()) {
            // Option A: Throw an error
        	throw new DuplicateClientException("The client '" + clientName + "' already has an API key.");
            
            // Option B: Automatically deactivate the old one (Rotation logic)
            // ApiKeyEntity oldKey = existingKey.get();
            // oldKey.setActive(false);
            // repository.save(oldKey);
        }
    	
    	
        // 1. Generate a human-readable prefix
        String prefix = "ak_" + UUID.randomUUID().toString().substring(0, 8);
        
        // 2. Generate a high-entropy secret
        byte[] randomBytes = new byte[32];
        secureRandom.nextBytes(randomBytes);
        String secret = Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes);
        
        String fullKey = prefix + "." + secret;

        // 3. Save the HASH, not the secret
        ApiKeyEntity entity = new ApiKeyEntity();
        entity.setClientName(clientName);
        entity.setKeyPrefix(prefix);
        entity.setHashedKey(encoder.encode(fullKey));
        entity.setCreatedAt(LocalDateTime.now());
        entity.setActive(true);
        
        repository.save(entity);

        return fullKey; // This is the ONLY time the user sees this
    }
}
