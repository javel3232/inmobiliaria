package com.inmobiliaria_api.inmobiliaria_api.infrastructure.persistence;

import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Client;
import com.inmobiliaria_api.inmobiliaria_api.domain.repositories.ClientRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ClientRepositoryImpl implements ClientRepository {
    
    private final ClientJpaRepository jpaRepository;
    
    public ClientRepositoryImpl(ClientJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }
    
    @Override
    public List<Client> findAll() {
        return jpaRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Client> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }
    
    @Override
    public Optional<Client> findByDocument(String document) {
        return jpaRepository.findByDocument(document).map(this::toDomain);
    }
    
    @Override
    public Optional<Client> findByEmail(String email) {
        return jpaRepository.findByEmail(email).map(this::toDomain);
    }
    
    @Override
    public Client save(Client client) {
        ClientJpaEntity entity = toEntity(client);
        ClientJpaEntity saved = jpaRepository.save(entity);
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
    
    private Client toDomain(ClientJpaEntity entity) {
        Client client = new Client();
        client.setId(entity.getId());
        client.setName(entity.getName());
        client.setLastName(entity.getLastName());
        client.setDocument(entity.getDocument());
        client.setEmail(entity.getEmail());
        client.setPhone(entity.getPhone());
        client.setAddress(entity.getAddress());
        client.setRegistrationDate(entity.getRegistrationDate());
        return client;
    }
    
    private ClientJpaEntity toEntity(Client client) {
        ClientJpaEntity entity = new ClientJpaEntity();
        entity.setId(client.getId());
        entity.setName(client.getName());
        entity.setLastName(client.getLastName());
        entity.setDocument(client.getDocument());
        entity.setEmail(client.getEmail());
        entity.setPhone(client.getPhone());
        entity.setAddress(client.getAddress());
        entity.setRegistrationDate(client.getRegistrationDate());
        return entity;
    }
}