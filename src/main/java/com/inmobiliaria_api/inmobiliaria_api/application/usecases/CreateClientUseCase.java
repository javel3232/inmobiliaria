package com.inmobiliaria_api.inmobiliaria_api.application.usecases;

import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Client;
import com.inmobiliaria_api.inmobiliaria_api.domain.repositories.ClientRepository;
import com.inmobiliaria_api.inmobiliaria_api.exception.DuplicateResourceException;
import org.springframework.stereotype.Service;

@Service
public class CreateClientUseCase {
    
    private final ClientRepository clientRepository;
    
    public CreateClientUseCase(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }
    
    public Client execute(Client client) {
        if (clientRepository.findByDocument(client.getDocument()).isPresent()) {
            throw new DuplicateResourceException("Ya existe un cliente con el documento: " + client.getDocument());
        }
        if (clientRepository.findByEmail(client.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Ya existe un cliente con el email: " + client.getEmail());
        }
        return clientRepository.save(client);
    }
}