package com.inmobiliaria_api.inmobiliaria_api.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientJpaRepository extends JpaRepository<ClientJpaEntity, Long> {
    Optional<ClientJpaEntity> findByDocument(String document);
    Optional<ClientJpaEntity> findByEmail(String email);
}