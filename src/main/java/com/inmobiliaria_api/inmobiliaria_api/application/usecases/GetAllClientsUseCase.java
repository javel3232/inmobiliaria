package com.inmobiliaria_api.inmobiliaria_api.application.usecases;

import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Client;
import com.inmobiliaria_api.inmobiliaria_api.domain.repositories.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetAllClientsUseCase {
    
    private final ClientRepository clientRepository;
    
    public GetAllClientsUseCase(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }
    
    public List<Client> execute() {
        return clientRepository.findAll();
    }
}