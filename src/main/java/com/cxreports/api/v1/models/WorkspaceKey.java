package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkspaceKey {

    private final Integer id;
    private final String code;

    @JsonCreator
    public WorkspaceKey(@JsonProperty("id") Integer id, @JsonProperty("code") String code) {
        this.id = id;
        this.code = code;
    }

    @JsonCreator
    public WorkspaceKey(@JsonProperty("id") Integer id) {
        this.id = id;
        this.code = null;
    }

    @JsonCreator
    public WorkspaceKey(@JsonProperty("code") String code) {
        this.id = null;
        this.code = code;
    }


    @JsonProperty("id")
    public Integer getId() {
        return id;
    }

    @JsonProperty("code")
    public String getCode() {
        return code;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WorkspaceKey that = (WorkspaceKey) o;
        return Objects.equals(id, that.id) && Objects.equals(code, that.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, code);
    }

    @Override
    public String toString() {
        return "WorkspaceKey{id=" + id + ", code='" + code + "'}";
    }
}