package com.spaceCraft.spaceCraft.domain;

public class SpaceCraft {
    private String id;
    private String name;
    private SpaceCraftStatus status;

    public SpaceCraft(String id, String name) {
        if (id == null) {
            throw new IllegalArgumentException("id cannot be null");
        }
        if (name == null) {
            throw new IllegalArgumentException("name cannot be null");
        }
        this.id = id;
        this.name = name;
        this.status = SpaceCraftStatus.DOCKED;

    }

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public SpaceCraftStatus getStatus() {
        return status;
    }

    public void updateStatus(SpaceCraftStatus status) {
        if(status == null) {
            throw new IllegalArgumentException("status cannot be null");
        }
        this.status = status;
    }
}
