package com.inmobiliaria_api.inmobiliaria_api.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PropertyDTO {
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
    private String ownerName;
    
    private Long agentId;
    private String agentName;
}