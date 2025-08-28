package com.cxreports.api.v1.models;

import java.util.Objects;

public class Workspace {
    private final int id;
    private final String name;
    private final String description;
    private final String code;

    public Workspace(int id, String name, String code, String description) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        this.code = Objects.requireNonNull(code, "Code cannot be null");
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getCode() {
        return code;
    }
}
