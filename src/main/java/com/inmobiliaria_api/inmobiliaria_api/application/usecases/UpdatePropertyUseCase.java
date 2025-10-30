package com.inmobiliaria_api.inmobiliaria_api.application.usecases;

import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Property;
import com.inmobiliaria_api.inmobiliaria_api.domain.repositories.PropertyRepository;
import com.inmobiliaria_api.inmobiliaria_api.exception.DuplicateResourceException;
import com.inmobiliaria_api.inmobiliaria_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UpdatePropertyUseCase {
    
    private final PropertyRepository propertyRepository;
    
    public UpdatePropertyUseCase(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }
    
    public Property execute(Long id, Property property) {
        Property existingProperty = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Propiedad no encontrada con ID: " + id));

        if (!existingProperty.getCode().equals(property.getCode()) && 
            propertyRepository.findByCode(property.getCode()).isPresent()) {
            throw new DuplicateResourceException("Ya existe una propiedad con el código: " + property.getCode());
        }

        property.setId(id);
        property.setCreationDate(existingProperty.getCreationDate());
        return propertyRepository.save(property);
    }
}