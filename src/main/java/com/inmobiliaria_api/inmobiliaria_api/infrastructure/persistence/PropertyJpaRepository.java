package com.inmobiliaria_api.inmobiliaria_api.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PropertyJpaRepository extends JpaRepository<PropertyJpaEntity, Long> {
    Optional<PropertyJpaEntity> findByCode(String code);
    List<PropertyJpaEntity> findByStatus(String status);
    List<PropertyJpaEntity> findByType(String type);
}