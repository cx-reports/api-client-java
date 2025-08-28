package com.cxreports.api.v1.models;

import java.util.Objects;

public class Report {

    private final int id;
    private final String name;
    private final int reportTypeId;
    private final String reportTypeName;
    private final String reportTemplateName;
    private final String previewImage;
    private final String themeName;
    private final boolean isDefault;

    public Report(int id, String name, int reportTypeId, String reportTypeName,
                  String reportTemplateName, String previewImage, String themeName, boolean isDefault) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        this.reportTypeId = reportTypeId;
        this.reportTypeName = Objects.requireNonNull(reportTypeName, "Report Type Name cannot be null");
        this.reportTemplateName = Objects.requireNonNull(reportTemplateName, "Report Template Name cannot be null");
        this.previewImage = previewImage;
        this.themeName = themeName;
        this.isDefault = isDefault;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getReportTypeId() { return reportTypeId; }
    public String getReportTypeName() { return reportTypeName; }
    public String getReportTemplateName() { return reportTemplateName; }
    public String getPreviewImage() { return previewImage; }
    public String getThemeName() { return themeName; }
    public boolean isDefault() { return isDefault; }
}
