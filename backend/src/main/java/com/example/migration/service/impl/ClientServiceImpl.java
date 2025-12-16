package com.example.migration.service.impl;

import com.example.migration.service.ClientService;
import org.springframework.stereotype.Service;
import com.example.migration.exception.ClientAlreadyMigratedException;
import com.example.migration.exception.ClientNotFoundException;
import com.example.migration.model.Client;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

/**
 * Service layer that handles the migration logic
 * and manages the in-memory client lists.
 */
@Service
public class ClientServiceImpl implements ClientService {

    private static final Logger log = LoggerFactory.getLogger(ClientService.class);

    /**
     * In-memory lists to store legacy and migrated clients
     */
    private final List<Client> legacyClients = new ArrayList<>();
    private final List<Client> newClients = new ArrayList<>();

    /**
     * Initializes with a few sample legacy clients at startup.
     */
    @PostConstruct
    void init() {
        /**
         *  Sample legacy clients (id, name, migrated status
         */
        legacyClients.add(new Client(101L, "Acme Corporation", false));
        legacyClients.add(new Client(102L, "Globex Inc.", false));
        legacyClients.add(new Client(103L, "Wayne Enterprises", false));
    }

    /**
     * Retrieves the list of legacy clients.
     * @return List of legacy clients
     */
    @Override
    public List<Client> getLegacyClients() {
        return legacyClients;
    }

    /**
     * Retrieves the list of migrated clients.
     * @return List of migrated clients
     */
    @Override
    public List<Client> getMigratedClients() {
        return newClients;
    }

    /**
     * Migrates a client from the legacy system to the new system.
     * @param id the client id to migrate
     * @throws ClientNotFoundException If client with the given id doesn't exist
     * @throws ClientAlreadyMigratedException If the client is already migrated
     */
    @Override
    public void migrateClient(Long id) {
        // Find the client in the legacy list
        Client client = legacyClients.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ClientNotFoundException(id));  // If not found, throw exception

        // If client is already migrated, throw exception
        if (client.isMigrated()) {
            throw new ClientAlreadyMigratedException(id);
        }

        // Migrate the client
        client.setMigrated(true);
        newClients.add(client);

        // Log the successful migration
        log.info("Migrated client {} successfully", id);
    }
}
