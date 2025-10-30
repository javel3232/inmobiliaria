package com.inmobiliaria_api.inmobiliaria_api.domain.repositories;

import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Contract;

import java.util.List;
import java.util.Optional;

public interface ContractRepository {
    List<Contract> findAll();
    Optional<Contract> findById(Long id);
    Optional<Contract> findByContractNumber(String contractNumber);
    List<Contract> findByStatus(String status);
    List<Contract> findByType(String type);
    Contract save(Contract contract);
    void deleteById(Long id);
    boolean existsById(Long id);
}