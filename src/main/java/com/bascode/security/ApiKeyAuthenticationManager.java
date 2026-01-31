package com.bascode.security;

import java.util.Collections;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.bascode.model.ApiKeyEntity;
import com.bascode.repository.ApiKeyRepository;

@Component
public class ApiKeyAuthenticationManager implements AuthenticationManager {

    private final ApiKeyRepository repository;
    private final PasswordEncoder passwordEncoder;

    public ApiKeyAuthenticationManager(ApiKeyRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String fullKey = (String) authentication.getPrincipal();

        
        // 1. Extract the prefix (e.g., "ak_7b2a9f1c" from "ak_7b2a9f1c.SECRET")
        if (fullKey == null || !fullKey.contains(".")) {
            throw new BadCredentialsException("Invalid API Key format.");
        }
        
        String prefix = fullKey.split("\\.")[0];

        // 2. Look up the key in the database by its prefix
        ApiKeyEntity keyEntity = repository.findByKeyPrefixAndActiveTrue(prefix)
            .orElseThrow(() -> new BadCredentialsException("API Key not found or deactivated."));

        // 3. Verify if the provided full key matches the stored hash
        // passwordEncoder.matches(rawPassword, encodedPassword)
        if (!passwordEncoder.matches(fullKey, keyEntity.getHashedKey())) {
            throw new BadCredentialsException("Invalid API Key secret.");
        }

        // 4. If we reach here, the key is valid!
        return new ApiKeyAuthentication(
            fullKey, 
            Collections.singletonList(new SimpleGrantedAuthority("ROLE_API"))
        );
    }
}



