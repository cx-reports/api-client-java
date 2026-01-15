package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class ReportType {
    private final Integer id;
    private final String name;
    private final String description;
    private final String code;
    private final Integer defaultReportId;
    private final String defaultReportName;

    @JsonCreator
    public ReportType(
            @JsonProperty("id") Integer id,
            @JsonProperty("name") String name,
            @JsonProperty("description") String description,
            @JsonProperty("code") String code,
            @JsonProperty("defaultReportId") Integer defaultReportId,
            @JsonProperty("defaultReportName") String defaultReportName) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.code = code;
        this.defaultReportId = defaultReportId;
        this.defaultReportName = defaultReportName;
    }

    @JsonProperty("id")
    public Integer getId() {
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

    @JsonProperty("defaultReportId")
    public Integer getDefaultReportId() {
        return defaultReportId;
    }

    @JsonProperty("defaultReportName")
    public String getDefaultReportName() {
        return defaultReportName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ReportType that = (ReportType) o;
        return Objects.equals(id, that.id) &&
                Objects.equals(name, that.name) &&
                Objects.equals(description, that.description) &&
                Objects.equals(code, that.code) &&
                Objects.equals(defaultReportId, that.defaultReportId) &&
                Objects.equals(defaultReportName, that.defaultReportName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, description, code, defaultReportId, defaultReportName);
    }

    @Override
    public String toString() {
        return "ReportType{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", code='" + code + '\'' +
                ", defaultReportId=" + defaultReportId +
                ", defaultReportName='" + defaultReportName + '\'' +
                '}';
    }
}