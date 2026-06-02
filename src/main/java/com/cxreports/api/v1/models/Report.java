package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Report {
    private final int id;
    private final String name;
    private final int reportTypeId;
    private final String reportTypeName;
    private final String reportTemplateName;
    private final String previewImage;
    private final String themeName;
    private final boolean isDefault;

    @JsonCreator
    public Report(
            @JsonProperty("id") int id,
            @JsonProperty("name") String name,
            @JsonProperty("reportTypeId") int reportTypeId,
            @JsonProperty("reportTypeName") String reportTypeName,
            @JsonProperty("reportTemplateName") String reportTemplateName,
            @JsonProperty("previewImage") String previewImage,
            @JsonProperty("themeName") String themeName,
            @JsonProperty("isDefault") boolean isDefault) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        this.reportTypeId = reportTypeId;
        this.reportTypeName = Objects.requireNonNull(reportTypeName, "Report Type Name cannot be null");
        this.reportTemplateName = Objects.requireNonNull(reportTemplateName, "Report Template Name cannot be null");
        this.previewImage = previewImage;
        this.themeName = themeName;
        this.isDefault = isDefault;
    }

    @JsonProperty("id")
    public int getId() { return id; }
    @JsonProperty("name")
    public String getName() { return name; }
    @JsonProperty("reportTypeId")
    public int getReportTypeId() { return reportTypeId; }
    @JsonProperty("reportTypeName")
    public String getReportTypeName() { return reportTypeName; }
    @JsonProperty("reportTemplateName")
    public String getReportTemplateName() { return reportTemplateName; }
    @JsonProperty("previewImage")
    public String getPreviewImage() { return previewImage; }
    @JsonProperty("themeName")
    public String getThemeName() { return themeName; }
    @JsonProperty("isDefault")
    public boolean isDefault() { return isDefault; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Report report = (Report) o;
        return id == report.id &&
                reportTypeId == report.reportTypeId &&
                isDefault == report.isDefault &&
                Objects.equals(name, report.name) &&
                Objects.equals(reportTypeName, report.reportTypeName) &&
                Objects.equals(reportTemplateName, report.reportTemplateName) &&
                Objects.equals(previewImage, report.previewImage) &&
                Objects.equals(themeName, report.themeName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, reportTypeId, reportTypeName, reportTemplateName);
    }

    @Override
    public String toString() {
        return "Report{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", reportTypeId=" + reportTypeId +
                ", reportTypeName='" + reportTypeName + '\'' +
                ", reportTemplateName='" + reportTemplateName + '\'' +
                ", previewImage='" + previewImage + '\'' +
                ", themeName='" + themeName + '\'' +
                ", isDefault=" + isDefault +
                '}';
    }
}
