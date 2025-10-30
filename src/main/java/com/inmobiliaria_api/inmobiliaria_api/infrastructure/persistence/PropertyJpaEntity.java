package com.inmobiliaria_api.inmobiliaria_api.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "properties")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PropertyJpaEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true)
    private String code;
    
    private String address;
    private String city;
    private String type;
    private Double areaM2;
    private Double price;
    private String status;
    private String description;
    
    @Column(name = "creation_date")
    private LocalDate creationDate;
    
    @Column(name = "owner_id")
    private Long ownerId;
    
    @Column(name = "agent_id")
    private Long agentId;
    
    @PrePersist
    protected void onCreate() {
        creationDate = LocalDate.now();
    }
}