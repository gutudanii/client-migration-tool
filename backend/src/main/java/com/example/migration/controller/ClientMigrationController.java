package com.example.migration.controller;

import com.example.migration.dto.response.ClientResponse;
import com.example.migration.dto.response.MigrateClientResponse;
import com.example.migration.model.Client;
import com.example.migration.service.ClientService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ClientMigrationController {

    private final ClientService clientService;

    /**
     * Constructor for ClientMigrationController.
     * @param clientService Service layer for client operations
     */
    public ClientMigrationController(ClientService clientService) {
        this.clientService = clientService;
    }

    /**
     * Endpoint to retrieve legacy clients.
     * @return List of legacy clients
     */
    @Operation(summary = "Get Legacy Clients",
            description = "Retrieve a list of legacy clients that have not been migrated yet.")
    @GetMapping("/legacy/clients")
    public List<ClientResponse> getLegacyClients() {
        return clientService.getLegacyClients()
                .stream()
                .map(c -> new ClientResponse(c.getId(), c.getName(), c.isMigrated()))
                .collect(Collectors.toList());
    }

    /**
     * Endpoint to retrieve migrated clients.
     * @return List of migrated clients
     */
    @Operation(summary = "Get Migrated Clients",
            description = "Retrieve a list of clients that have been successfully migrated.")
    @GetMapping("/new/clients")
    public List<ClientResponse> getMigratedClients() {
        return clientService.getMigratedClients()
                .stream()
                .map(c -> new ClientResponse(c.getId(), c.getName(), c.isMigrated()))
                .collect(Collectors.toList());
    }

    /**
     * Endpoint to migrate a client by ID.
     * @param id ID of the client to migrate
     * @return Response containing migration details
     */
    @Operation(summary = "Migrate Client",
            description = "Migrate a client from the legacy system to the new system by providing the client ID.")
    @PostMapping("/migrate/{id}")
    public MigrateClientResponse migrateClient(@PathVariable Long id) {
        clientService.migrateClient(id);
        Client migratedClient = clientService.getMigratedClients().stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .get();

        return new MigrateClientResponse(
                migratedClient.getId(),
                migratedClient.getName(),
                migratedClient.isMigrated(),
                "Client migrated successfully"
        );
    }
}
