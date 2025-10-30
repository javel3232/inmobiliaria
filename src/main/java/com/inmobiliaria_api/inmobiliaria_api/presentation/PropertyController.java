package com.inmobiliaria_api.inmobiliaria_api.presentation;

import com.inmobiliaria_api.inmobiliaria_api.application.usecases.*;
import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Property;
import com.inmobiliaria_api.inmobiliaria_api.dto.PropertyDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/properties")
@CrossOrigin(origins = "*")
public class PropertyController {

    private final CreatePropertyUseCase createPropertyUseCase;
    private final GetAllPropertiesUseCase getAllPropertiesUseCase;
    private final GetPropertyByIdUseCase getPropertyByIdUseCase;
    private final UpdatePropertyUseCase updatePropertyUseCase;
    private final DeletePropertyUseCase deletePropertyUseCase;

    public PropertyController(CreatePropertyUseCase createPropertyUseCase,
                             GetAllPropertiesUseCase getAllPropertiesUseCase,
                             GetPropertyByIdUseCase getPropertyByIdUseCase,
                             UpdatePropertyUseCase updatePropertyUseCase,
                             DeletePropertyUseCase deletePropertyUseCase) {
        this.createPropertyUseCase = createPropertyUseCase;
        this.getAllPropertiesUseCase = getAllPropertiesUseCase;
        this.getPropertyByIdUseCase = getPropertyByIdUseCase;
        this.updatePropertyUseCase = updatePropertyUseCase;
        this.deletePropertyUseCase = deletePropertyUseCase;
    }

    @GetMapping
    public ResponseEntity<List<PropertyDTO>> getAllProperties() {
        List<Property> properties = getAllPropertiesUseCase.execute();
        List<PropertyDTO> propertyDTOs = properties.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(propertyDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PropertyDTO> getPropertyById(@PathVariable Long id) {
        Property property = getPropertyByIdUseCase.execute(id);
        return ResponseEntity.ok(toDTO(property));
    }

    @PostMapping
    public ResponseEntity<PropertyDTO> createProperty(@RequestBody PropertyDTO propertyDTO) {
        Property property = toDomain(propertyDTO);
        Property createdProperty = createPropertyUseCase.execute(property);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDTO(createdProperty));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PropertyDTO> updateProperty(@PathVariable Long id, @RequestBody PropertyDTO propertyDTO) {
        Property property = toDomain(propertyDTO);
        Property updatedProperty = updatePropertyUseCase.execute(id, property);
        return ResponseEntity.ok(toDTO(updatedProperty));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long id) {
        deletePropertyUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }

    private PropertyDTO toDTO(Property property) {
        PropertyDTO dto = new PropertyDTO();
        dto.setId(property.getId());
        dto.setCode(property.getCode());
        dto.setAddress(property.getAddress());
        dto.setCity(property.getCity());
        dto.setType(property.getType());
        dto.setAreaM2(property.getAreaM2());
        dto.setPrice(property.getPrice());
        dto.setStatus(property.getStatus());
        dto.setDescription(property.getDescription());
        dto.setCreationDate(property.getCreationDate());
        dto.setOwnerId(property.getOwnerId());
        dto.setAgentId(property.getAgentId());
        return dto;
    }

    private Property toDomain(PropertyDTO dto) {
        Property property = new Property();
        property.setId(dto.getId());
        property.setCode(dto.getCode());
        property.setAddress(dto.getAddress());
        property.setCity(dto.getCity());
        property.setType(dto.getType());
        property.setAreaM2(dto.getAreaM2());
        property.setPrice(dto.getPrice());
        property.setStatus(dto.getStatus());
        property.setDescription(dto.getDescription());
        property.setOwnerId(dto.getOwnerId());
        property.setAgentId(dto.getAgentId());
        return property;
    }
}