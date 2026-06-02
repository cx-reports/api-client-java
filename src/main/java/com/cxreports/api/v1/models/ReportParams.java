package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReportParams {

    private final WorkspaceKey workspace;
    private final ReportKey report;
    private final ReportQueryParams queryParams;

    @JsonCreator
    public ReportParams(@JsonProperty("workspace") WorkspaceKey workspace, @JsonProperty("report") ReportKey report, @JsonProperty("queryParams") ReportQueryParams queryParams) {
        this.workspace = workspace;
        this.report = report;
        this.queryParams = queryParams;
    }

    @JsonProperty("workspace")
    public WorkspaceKey getWorkspace() {
        return workspace;
    }

    @JsonProperty("report")
    public ReportKey getReport() {
        return report;
    }

    @JsonProperty("queryParams")
    public ReportQueryParams getQueryParams() {
        return queryParams;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ReportParams that = (ReportParams) o;
        return Objects.equals(workspace, that.workspace) && Objects.equals(report, that.report) && Objects.equals(queryParams, that.queryParams);
    }

    @Override
    public int hashCode() {
        return Objects.hash(workspace, report, queryParams);
    }

    @Override
    public String toString() {
        return "ReportParams{" + "workspace=" + workspace + ", report=" + report + ", queryParams=" + queryParams + '}';
    }
}
