package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Represents a report template available for export.
 * Returned by the templates endpoint (GET api/v1/ws/{workspaceId}/templates).
 */
public class ReportTemplate {
    private final int id;
    private final String code;
    private final String name;

    @JsonCreator
    public ReportTemplate(
            @JsonProperty("id") int id,
            @JsonProperty("code") String code,
            @JsonProperty("name") String name) {
        this.id = id;
        this.code = code;
        this.name = name;
    }

    @JsonProperty("id")
    public int getId() {
        return id;
    }

    @JsonProperty("code")
    public String getCode() {
        return code;
    }

    @JsonProperty("name")
    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ReportTemplate that = (ReportTemplate) o;
        return id == that.id &&
                Objects.equals(code, that.code) &&
                Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, code, name);
    }

    @Override
    public String toString() {
        return "ReportTemplate{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
