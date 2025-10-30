package com.inmobiliaria_api.inmobiliaria_api.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AgentDTO {
    private Long id;
    private String name;
    private String lastName;
    private String document;
    private String email;
    private String phone;
    private String license;
    private LocalDate hireDate;
}