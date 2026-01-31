package com.bascode.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bascode.model.ApiKeyEntity;

@Repository
public interface ApiKeyRepository extends JpaRepository<ApiKeyEntity, Long> {
    // Used by the Auth Manager to find the hashed key for verification
    Optional<ApiKeyEntity> findByKeyPrefixAndActiveTrue(String keyPrefix);

	Optional<ApiKeyEntity> findByClientName(String clientName);
}
