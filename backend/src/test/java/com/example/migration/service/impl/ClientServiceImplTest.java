package com.example.migration.service.impl;

import com.example.migration.exception.ClientAlreadyMigratedException;
import com.example.migration.exception.ClientNotFoundException;
import com.example.migration.model.Client;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ClientServiceImplTest {

    private ClientServiceImpl clientService;

    @BeforeEach
    void setUp() {
        clientService = new ClientServiceImpl();
        clientService.init(); // manually call @PostConstruct
    }

    @Test
    void getLegacyClients_initialClients() {
        List<Client> legacyClients = clientService.getLegacyClients();
        assertThat(legacyClients).hasSize(3);
        assertThat(legacyClients.stream().noneMatch(Client::isMigrated)).isTrue();
    }

    @Test
    void getMigratedClients_initiallyEmpty() {
        List<Client> migratedClients = clientService.getMigratedClients();
        assertThat(migratedClients).isEmpty();
    }

    @Test
    void migrateClient_success() {
        clientService.migrateClient(101L);
        List<Client> legacyClients = clientService.getLegacyClients();
        Client migrated = legacyClients.stream().filter(c -> c.getId() == 101L).findFirst().orElseThrow();
        assertThat(migrated.isMigrated()).isTrue();
        List<Client> migratedClients = clientService.getMigratedClients();
        assertThat(migratedClients).contains(migrated);
    }

    @Test
    void migrateClient_notFound() {
        assertThrows(ClientNotFoundException.class, () -> clientService.migrateClient(999L));
    }

    @Test
    void migrateClient_alreadyMigrated() {
        clientService.migrateClient(102L);
        assertThrows(ClientAlreadyMigratedException.class, () -> clientService.migrateClient(102L));
    }
}

