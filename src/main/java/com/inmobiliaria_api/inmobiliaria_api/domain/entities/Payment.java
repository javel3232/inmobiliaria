package com.inmobiliaria_api.inmobiliaria_api.domain.entities;

import java.time.LocalDate;

public class Payment {
    private Long id;
    private Double amount;
    private LocalDate paymentDate;
    private String paymentMethod;
    private String reference;
    private String observations;
    private LocalDate creationDate;
    private Long contractId;

    public Payment() {}

    public Payment(Double amount, LocalDate paymentDate, String paymentMethod, 
                  String reference, String observations, Long contractId) {
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.reference = reference;
        this.observations = observations;
        this.contractId = contractId;
        this.creationDate = LocalDate.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
    
    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }
    
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
    
    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }
    
    public LocalDate getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDate creationDate) { this.creationDate = creationDate; }
    
    public Long getContractId() { return contractId; }
    public void setContractId(Long contractId) { this.contractId = contractId; }
}