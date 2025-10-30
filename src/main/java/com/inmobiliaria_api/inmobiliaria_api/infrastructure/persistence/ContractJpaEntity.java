package com.inmobiliaria_api.inmobiliaria_api.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "contracts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContractJpaEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true)
    private String contractNumber;
    
    private String type;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double value;
    private String status;
    private String conditions;
    
    @Column(name = "creation_date")
    private LocalDate creationDate;
    
    @Column(name = "property_id")
    private Long propertyId;
    
    @Column(name = "client_id")
    private Long clientId;
    
    @Column(name = "agent_id")
    private Long agentId;
    
    @PrePersist
    protected void onCreate() {
        creationDate = LocalDate.now();
    }
}