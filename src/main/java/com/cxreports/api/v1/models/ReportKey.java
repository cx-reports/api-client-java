package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReportKey {

    private final Integer id;
    private final String typeCode;

    @JsonCreator
    public ReportKey(@JsonProperty("id") Integer id, @JsonProperty("typeCode") String typeCode) {
        this.id = id;
        this.typeCode = typeCode;
    }

    @JsonCreator
    public ReportKey(@JsonProperty("id") Integer id) {
        this.id = id;
        this.typeCode = null;
    }
    
    public Integer getId() {
        return id;
    }

    public String getTypeCode() {
        return typeCode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ReportKey that = (ReportKey) o;
        return Objects.equals(id, that.id) && Objects.equals(typeCode, that.typeCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, typeCode);
    }

    @Override
    public String toString() {
        return "ReportKey{id=" + id + ", typeCode='" + typeCode + "'}";
    }
}
