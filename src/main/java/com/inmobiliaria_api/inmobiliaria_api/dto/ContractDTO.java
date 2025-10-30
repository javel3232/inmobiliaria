package com.inmobiliaria_api.inmobiliaria_api.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ContractDTO {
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
    private String propertyCode;
    
    private Long clientId;
    private String clientName;
    
    private Long agentId;
    private String agentName;
}