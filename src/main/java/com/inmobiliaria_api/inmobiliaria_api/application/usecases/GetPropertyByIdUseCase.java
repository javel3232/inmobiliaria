package com.inmobiliaria_api.inmobiliaria_api.application.usecases;

import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Property;
import com.inmobiliaria_api.inmobiliaria_api.domain.repositories.PropertyRepository;
import com.inmobiliaria_api.inmobiliaria_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class GetPropertyByIdUseCase {
    
    private final PropertyRepository propertyRepository;
    
    public GetPropertyByIdUseCase(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }
    
    public Property execute(Long id) {
        return propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Propiedad no encontrada con ID: " + id));
    }
}