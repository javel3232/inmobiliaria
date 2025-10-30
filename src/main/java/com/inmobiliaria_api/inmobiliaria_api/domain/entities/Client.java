package com.inmobiliaria_api.inmobiliaria_api.domain.entities;

import java.time.LocalDate;

public class Client {
    private Long id;
    private String name;
    private String lastName;
    private String document;
    private String email;
    private String phone;
    private String address;
    private LocalDate registrationDate;

    public Client() {}

    public Client(String name, String lastName, String document, String email, String phone, String address) {
        this.name = name;
        this.lastName = lastName;
        this.document = document;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.registrationDate = LocalDate.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getDocument() { return document; }
    public void setDocument(String document) { this.document = document; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public LocalDate getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDate registrationDate) { this.registrationDate = registrationDate; }
}