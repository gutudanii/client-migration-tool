package com.example.migration.model;

/**
 * Represents a client in the migration System.
 * This can be a legacy client or a migrated client.
 */
public class Client {
    private Long id;
    private String name;
    private boolean migrated;

    /**
     * Constructor for the Client class.
     *
     * @param id        Unique identifier of the client
     * @param name      Name of the client
     * @param migrated  Migration status
     */
    public Client(Long id, String name, boolean migrated) {
        this.id = id;
        this.name = name;
        this.migrated = migrated;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public boolean isMigrated() {
        return migrated;
    }
    public void setMigrated(boolean migrated) {
        this.migrated = migrated;
    }

    /**
     * to String method
     * @return
     */
    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", migrated=" + migrated +
                '}';
    }
}
