package com.inmobiliaria_api.inmobiliaria_api.domain.entities;

import java.time.LocalDate;

public class Property {
    private Long id;
    private String code;
    private String address;
    private String city;
    private String type;
    private Double areaM2;
    private Double price;
    private String status;
    private String description;
    private LocalDate creationDate;
    private Long ownerId;
    private Long agentId;

    public Property() {}

    public Property(String code, String address, String city, String type, Double areaM2, 
                   Double price, String status, String description, Long ownerId, Long agentId) {
        this.code = code;
        this.address = address;
        this.city = city;
        this.type = type;
        this.areaM2 = areaM2;
        this.price = price;
        this.status = status;
        this.description = description;
        this.ownerId = ownerId;
        this.agentId = agentId;
        this.creationDate = LocalDate.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public Double getAreaM2() { return areaM2; }
    public void setAreaM2(Double areaM2) { this.areaM2 = areaM2; }
    
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public LocalDate getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDate creationDate) { this.creationDate = creationDate; }
    
    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
    
    public Long getAgentId() { return agentId; }
    public void setAgentId(Long agentId) { this.agentId = agentId; }
}