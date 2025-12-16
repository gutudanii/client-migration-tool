package com.example.migration.dto.response;

/**
 * DTO representing a client in API responses.
 */
public class ClientResponse {

    private Long id;
    private String name;
    private boolean migrated;

    /**
     * Constructor for ClientResponse.
     * @param id        Unique identifier of the client
     * @param name      Name of the client
     * @param migrated  Migration status
     */
    public ClientResponse(Long id, String name, boolean migrated) {
        this.id = id;
        this.name = name;
        this.migrated = migrated;
    }

    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public boolean isMigrated() {
        return migrated;
    }
}
