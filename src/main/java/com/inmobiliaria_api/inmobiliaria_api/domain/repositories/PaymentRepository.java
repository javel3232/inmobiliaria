package com.inmobiliaria_api.inmobiliaria_api.domain.repositories;

import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Payment;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository {
    List<Payment> findAll();
    Optional<Payment> findById(Long id);
    List<Payment> findByContractId(Long contractId);
    List<Payment> findByPaymentMethod(String paymentMethod);
    Payment save(Payment payment);
    void deleteById(Long id);
    boolean existsById(Long id);
}