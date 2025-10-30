package com.inmobiliaria_api.inmobiliaria_api.domain.repositories;

import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Owner;

import java.util.List;
import java.util.Optional;

public interface OwnerRepository {
    List<Owner> findAll();
    Optional<Owner> findById(Long id);
    Optional<Owner> findByDocument(String document);
    Optional<Owner> findByEmail(String email);
    Owner save(Owner owner);
    void deleteById(Long id);
    boolean existsById(Long id);
}