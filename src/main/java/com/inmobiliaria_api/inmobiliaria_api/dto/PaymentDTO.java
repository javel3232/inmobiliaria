package com.inmobiliaria_api.inmobiliaria_api.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PaymentDTO {
    private Long id;
    private Double amount;
    private LocalDate paymentDate;
    private String paymentMethod;
    private String reference;
    private String observations;
    private LocalDate creationDate;
    
    private Long contractId;
    private String contractNumber;
}