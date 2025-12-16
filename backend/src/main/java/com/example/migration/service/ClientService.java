package com.example.migration.service;

import com.example.migration.model.Client;

import java.util.List;

/**
 * Service interface for managing client migrations.
 */
public interface ClientService {
    /**
     * Retrieves the list of legacy clients.
     * @return List of legacy clients
     */
    List<Client> getLegacyClients();

    /**
     * Retrieves the list of migrated clients.
     * @return List of migrated clients
     */
    List<Client> getMigratedClients();

    /**
     * Migrates a client by its ID.
     * @param id ID of the client to migrate
     */
    void migrateClient(Long id);
}
