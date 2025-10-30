package com.inmobiliaria_api.inmobiliaria_api.infrastructure.persistence;

import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Property;
import com.inmobiliaria_api.inmobiliaria_api.domain.repositories.PropertyRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class PropertyRepositoryImpl implements PropertyRepository {
    
    private final PropertyJpaRepository jpaRepository;
    
    public PropertyRepositoryImpl(PropertyJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }
    
    @Override
    public List<Property> findAll() {
        return jpaRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Property> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }
    
    @Override
    public Optional<Property> findByCode(String code) {
        return jpaRepository.findByCode(code).map(this::toDomain);
    }
    
    @Override
    public List<Property> findByStatus(String status) {
        return jpaRepository.findByStatus(status).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Property> findByType(String type) {
        return jpaRepository.findByType(type).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public Property save(Property property) {
        PropertyJpaEntity entity = toEntity(property);
        PropertyJpaEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }
    
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
    
    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }
    
    private Property toDomain(PropertyJpaEntity entity) {
        Property property = new Property();
        property.setId(entity.getId());
        property.setCode(entity.getCode());
        property.setAddress(entity.getAddress());
        property.setCity(entity.getCity());
        property.setType(entity.getType());
        property.setAreaM2(entity.getAreaM2());
        property.setPrice(entity.getPrice());
        property.setStatus(entity.getStatus());
        property.setDescription(entity.getDescription());
        property.setCreationDate(entity.getCreationDate());
        property.setOwnerId(entity.getOwnerId());
        property.setAgentId(entity.getAgentId());
        return property;
    }
    
    private PropertyJpaEntity toEntity(Property property) {
        PropertyJpaEntity entity = new PropertyJpaEntity();
        entity.setId(property.getId());
        entity.setCode(property.getCode());
        entity.setAddress(property.getAddress());
        entity.setCity(property.getCity());
        entity.setType(property.getType());
        entity.setAreaM2(property.getAreaM2());
        entity.setPrice(property.getPrice());
        entity.setStatus(property.getStatus());
        entity.setDescription(property.getDescription());
        entity.setCreationDate(property.getCreationDate());
        entity.setOwnerId(property.getOwnerId());
        entity.setAgentId(property.getAgentId());
        return entity;
    }
}