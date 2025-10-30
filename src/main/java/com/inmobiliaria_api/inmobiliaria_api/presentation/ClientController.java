package com.inmobiliaria_api.inmobiliaria_api.presentation;

import com.inmobiliaria_api.inmobiliaria_api.application.usecases.CreateClientUseCase;
import com.inmobiliaria_api.inmobiliaria_api.application.usecases.GetAllClientsUseCase;
import com.inmobiliaria_api.inmobiliaria_api.application.usecases.GetClientByIdUseCase;
import com.inmobiliaria_api.inmobiliaria_api.domain.entities.Client;
import com.inmobiliaria_api.inmobiliaria_api.dto.ClientDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin(origins = "*")
public class ClientController {

    private final CreateClientUseCase createClientUseCase;
    private final GetAllClientsUseCase getAllClientsUseCase;
    private final GetClientByIdUseCase getClientByIdUseCase;

    public ClientController(CreateClientUseCase createClientUseCase,
                           GetAllClientsUseCase getAllClientsUseCase,
                           GetClientByIdUseCase getClientByIdUseCase) {
        this.createClientUseCase = createClientUseCase;
        this.getAllClientsUseCase = getAllClientsUseCase;
        this.getClientByIdUseCase = getClientByIdUseCase;
    }

    @GetMapping
    public ResponseEntity<List<ClientDTO>> getAllClients() {
        List<Client> clients = getAllClientsUseCase.execute();
        List<ClientDTO> clientDTOs = clients.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(clientDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientDTO> getClientById(@PathVariable Long id) {
        Client client = getClientByIdUseCase.execute(id);
        return ResponseEntity.ok(toDTO(client));
    }

    @PostMapping
    public ResponseEntity<ClientDTO> createClient(@RequestBody ClientDTO clientDTO) {
        Client client = toDomain(clientDTO);
        Client createdClient = createClientUseCase.execute(client);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDTO(createdClient));
    }

    private ClientDTO toDTO(Client client) {
        ClientDTO dto = new ClientDTO();
        dto.setId(client.getId());
        dto.setName(client.getName());
        dto.setLastName(client.getLastName());
        dto.setDocument(client.getDocument());
        dto.setEmail(client.getEmail());
        dto.setPhone(client.getPhone());
        dto.setAddress(client.getAddress());
        dto.setRegistrationDate(client.getRegistrationDate());
        return dto;
    }

    private Client toDomain(ClientDTO dto) {
        Client client = new Client();
        client.setId(dto.getId());
        client.setName(dto.getName());
        client.setLastName(dto.getLastName());
        client.setDocument(dto.getDocument());
        client.setEmail(dto.getEmail());
        client.setPhone(dto.getPhone());
        client.setAddress(dto.getAddress());
        return client;
    }
}