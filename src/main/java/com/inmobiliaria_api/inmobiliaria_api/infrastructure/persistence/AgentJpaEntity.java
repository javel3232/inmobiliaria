package com.inmobiliaria_api.inmobiliaria_api.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "agents")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AgentJpaEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String lastName;
    
    @Column(unique = true)
    private String document;
    
    @Column(unique = true)
    private String email;
    
    private String phone;
    
    @Column(unique = true)
    private String license;
    
    @Column(name = "hire_date")
    private LocalDate hireDate;
    
    @PrePersist
    protected void onCreate() {
        hireDate = LocalDate.now();
    }
}