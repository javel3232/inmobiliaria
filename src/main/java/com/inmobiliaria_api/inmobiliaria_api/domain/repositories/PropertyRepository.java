package com.inmobiliaria_api.inmobiliaria_api.domain.repositories;

import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Property;

import java.util.List;
import java.util.Optional;

public interface PropertyRepository {
    List<Property> findAll();
    Optional<Property> findById(Long id);
    Optional<Property> findByCode(String code);
    List<Property> findByStatus(String status);
    List<Property> findByType(String type);
    Property save(Property property);
    void deleteById(Long id);
    boolean existsById(Long id);
}