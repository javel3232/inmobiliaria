package com.inmobiliaria_api.inmobiliaria_api.application.usecases;

import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Property;
import com.inmobiliaria_api.inmobiliaria_api.domain.repositories.PropertyRepository;
import com.inmobiliaria_api.inmobiliaria_api.exception.DuplicateResourceException;
import org.springframework.stereotype.Service;

@Service
public class CreatePropertyUseCase {
    
    private final PropertyRepository propertyRepository;
    
    public CreatePropertyUseCase(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }
    
    public Property execute(Property property) {
        if (propertyRepository.findByCode(property.getCode()).isPresent()) {
            throw new DuplicateResourceException("Ya existe una propiedad con el código: " + property.getCode());
        }
        return propertyRepository.save(property);
    }
}