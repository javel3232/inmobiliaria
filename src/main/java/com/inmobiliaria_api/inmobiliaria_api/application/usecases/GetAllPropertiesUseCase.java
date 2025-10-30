package com.inmobiliaria_api.inmobiliaria_api.application.usecases;

import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Property;
import com.inmobiliaria_api.inmobiliaria_api.domain.repositories.PropertyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetAllPropertiesUseCase {
    
    private final PropertyRepository propertyRepository;
    
    public GetAllPropertiesUseCase(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }
    
    public List<Property> execute() {
        return propertyRepository.findAll();
    }
}