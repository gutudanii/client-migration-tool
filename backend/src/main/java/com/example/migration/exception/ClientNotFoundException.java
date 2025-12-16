package com.example.migration.exception;

/**
 * Thrown when a client with the specified ID is not found in the legacy clients list.
 */
public class ClientNotFoundException extends RuntimeException {

    public ClientNotFoundException(Long id) {
        super("Client not found with id: " + id);
    }
}
