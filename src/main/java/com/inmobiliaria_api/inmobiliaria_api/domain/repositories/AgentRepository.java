package com.inmobiliaria_api.inmobiliaria_api.domain.repositories;

import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Agent;

import java.util.List;
import java.util.Optional;

public interface AgentRepository {
    List<Agent> findAll();
    Optional<Agent> findById(Long id);
    Optional<Agent> findByDocument(String document);
    Optional<Agent> findByEmail(String email);
    Optional<Agent> findByLicense(String license);
    Agent save(Agent agent);
    void deleteById(Long id);
    boolean existsById(Long id);
}