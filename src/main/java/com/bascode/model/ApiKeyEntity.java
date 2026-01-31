package com.bascode.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class ApiKeyEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String clientName; // Who owns this?
    private String keyPrefix;  // The "id" of the key (e.g., "myapi_")
    private String hashedKey;  // The BCrypt hash of the full key
    
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;
    private boolean active = true;
}
