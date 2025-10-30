package com.inmobiliaria_api.inmobiliaria_api.application.usecases;

import com.inmobiliaria_api.inmobiliaria_api.domain.repositories.PropertyRepository;
import com.inmobiliaria_api.inmobiliaria_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class DeletePropertyUseCase {
    
    private final PropertyRepository propertyRepository;
    
    public DeletePropertyUseCase(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }
    
    public void execute(Long id) {
        if (!propertyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Propiedad no encontrada con ID: " + id);
        }
        propertyRepository.deleteById(id);
    }
}