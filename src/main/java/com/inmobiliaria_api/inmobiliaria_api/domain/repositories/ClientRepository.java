package com.inmobiliaria_api.inmobiliaria_api.domain.repositories;

import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Client;

import java.util.List;
import java.util.Optional;

public interface ClientRepository {
    List<Client> findAll();
    Optional<Client> findById(Long id);
    Optional<Client> findByDocument(String document);
    Optional<Client> findByEmail(String email);
    Client save(Client client);
    void deleteById(Long id);
    boolean existsById(Long id);
}