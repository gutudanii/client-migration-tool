package com.example.migration.dto.response;

/**
 * DTO representing the response after migrating a client.
 */
public class MigrateClientResponse {

    private Long id;
    private String name;
    private boolean migrated;
    private String message;

    /**
     * Constructor for MigrateClientResponse.
     * @param id        Unique identifier of the client
     * @param name      Name of the client
     * @param migrated  Migration status
     * @param message   Additional message regarding the migration
     */
    public MigrateClientResponse(Long id, String name, boolean migrated, String message) {
        this.id = id;
        this.name = name;
        this.migrated = migrated;
        this.message = message;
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
    public String getMessage() {
        return message;
    }
}
