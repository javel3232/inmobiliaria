package com.inmobiliaria_api.inmobiliaria_api.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "clients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientJpaEntity {
    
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
    private String address;
    
    @Column(name = "registration_date")
    private LocalDate registrationDate;
    
    @PrePersist
    protected void onCreate() {
        registrationDate = LocalDate.now();
    }
}