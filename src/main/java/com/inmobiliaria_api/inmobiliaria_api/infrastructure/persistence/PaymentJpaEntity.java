package com.inmobiliaria_api.inmobiliaria_api.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "payments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentJpaEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Double amount;
    private LocalDate paymentDate;
    private String paymentMethod;
    private String reference;
    private String observations;
    
    @Column(name = "creation_date")
    private LocalDate creationDate;
    
    @Column(name = "contract_id")
    private Long contractId;
    
    @PrePersist
    protected void onCreate() {
        creationDate = LocalDate.now();
    }
}