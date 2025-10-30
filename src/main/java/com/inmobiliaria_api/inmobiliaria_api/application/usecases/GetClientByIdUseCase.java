package com.inmobiliaria_api.inmobiliaria_api.application.usecases;

import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Client;
import com.inmobiliaria_api.inmobiliaria_api.domain.repositories.ClientRepository;
import com.inmobiliaria_api.inmobiliaria_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class GetClientByIdUseCase {
    
    private final ClientRepository clientRepository;
    
    public GetClientByIdUseCase(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }
    
    public Client execute(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + id));
    }
}