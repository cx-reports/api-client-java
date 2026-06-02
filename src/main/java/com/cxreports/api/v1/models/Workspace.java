package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Workspace {
    private final int id;
    private final String name;
    private final String description;
    private final String code;

    @JsonCreator
    public Workspace(@JsonProperty("id") int id,
                     @JsonProperty("name") String name,
                     @JsonProperty("code") String code,
                     @JsonProperty("description") String description) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        this.code = Objects.requireNonNull(code, "Code cannot be null");
        this.description = description;
    }
    @JsonProperty("id")
    public int getId() {
        return id;
    }
    @JsonProperty("name")
    public String getName() {
        return name;
    }
    @JsonProperty("description")
    public String getDescription() {
        return description;
    }
    @JsonProperty("code")
    public String getCode() {
        return code;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Workspace workspace = (Workspace) o;
        return id == workspace.id &&
                Objects.equals(name, workspace.name) &&
                Objects.equals(code, workspace.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, code);
    }

    @Override
    public String toString() {
        return "Workspace{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + (description != null ? description : "") + '\'' +
                ", code='" + code + '\'' +
                '}';
    }
}
