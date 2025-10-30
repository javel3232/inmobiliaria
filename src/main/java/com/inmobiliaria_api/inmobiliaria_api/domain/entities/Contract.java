package com.inmobiliaria_api.inmobiliaria_api.domain.entities;

import java.time.LocalDate;

public class Contract {
    private Long id;
    private String contractNumber;
    private String type;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double value;
    private String status;
    private String conditions;
    private LocalDate creationDate;
    private Long propertyId;
    private Long clientId;
    private Long agentId;

    public Contract() {}

    public Contract(String contractNumber, String type, LocalDate startDate, LocalDate endDate, 
                   Double value, String status, String conditions, Long propertyId, Long clientId, Long agentId) {
        this.contractNumber = contractNumber;
        this.type = type;
        this.startDate = startDate;
        this.endDate = endDate;
        this.value = value;
        this.status = status;
        this.conditions = conditions;
        this.propertyId = propertyId;
        this.clientId = clientId;
        this.agentId = agentId;
        this.creationDate = LocalDate.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getContractNumber() { return contractNumber; }
    public void setContractNumber(String contractNumber) { this.contractNumber = contractNumber; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    
    public Double getValue() { return value; }
    public void setValue(Double value) { this.value = value; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getConditions() { return conditions; }
    public void setConditions(String conditions) { this.conditions = conditions; }
    
    public LocalDate getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDate creationDate) { this.creationDate = creationDate; }
    
    public Long getPropertyId() { return propertyId; }
    public void setPropertyId(Long propertyId) { this.propertyId = propertyId; }
    
    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }
    
    public Long getAgentId() { return agentId; }
    public void setAgentId(Long agentId) { this.agentId = agentId; }
}