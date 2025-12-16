package com.example.migration.exception;

/**
 * Thrown when attempting to migrate a client that has already been migrated.
 */
public class ClientAlreadyMigratedException extends RuntimeException {

    public ClientAlreadyMigratedException(Long id) {
        super("Client already migrated with id: " + id);
    }
}

