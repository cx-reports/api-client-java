package com.cxreports.api.v1.models;

import com.cxreports.api.v1.services.util.ExportFormat;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExportParams {

    private JsonNode params;
    private JsonNode data;
    private String lang;
    private String timezone;
    private ExportFormat format;
    private Boolean includeAttachments;
    private List<Integer> excludePages;
    private Integer tempDataId;
    private String theme;
    private String template;
    private Boolean accessible;

    @JsonCreator
    public ExportParams(JsonNode params, JsonNode data, String lang, String timezone, ExportFormat format, Boolean includeAttachments, List<Integer> excludePages, Integer tempDataId, String theme, String template) {
        this.params = params;
        this.data = data;
        this.lang = lang;
        this.timezone = timezone;
        this.format = format;
        this.includeAttachments = includeAttachments;
        this.excludePages = excludePages;
        this.tempDataId = tempDataId;
        this.theme = theme;
        this.template = template;
    }

    @JsonProperty("params")
    public JsonNode getParams() {
        return params;
    }

    public void setParams(JsonNode params) {
        this.params = params;
    }

    @JsonProperty("data")
    public JsonNode getData() {
        return data;
    }

    public void setData(JsonNode data) {
        this.data = data;
    }

    @JsonProperty("lang")
    public String getLang() {
        return lang;
    }

    public void setLang(String lang) {
        this.lang = lang;
    }

    @JsonProperty("timezone")
    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    @JsonProperty("format")
    public ExportFormat getFormat() {
        return format;
    }

    public void setFormat(ExportFormat format) {
        this.format = format;
    }

    @JsonProperty("includeAttachments")
    public Boolean getIncludeAttachments() {
        return includeAttachments;
    }

    public void setIncludeAttachments(Boolean includeAttachments) {
        this.includeAttachments = includeAttachments;
    }

    /** Ids of the pages to leave out, as returned by the report pages endpoint. These are not page numbers. */
    @JsonProperty("excludePages")
    public List<Integer> getExcludePages() {
        return excludePages;
    }

    public void setExcludePages(List<Integer> excludePages) {
        this.excludePages = excludePages;
    }

    @JsonProperty("tempDataId")
    public Integer getTempDataId() {
        return tempDataId;
    }

    public void setTempDataId(Integer tempDataId) {
        this.tempDataId = tempDataId;
    }

    /** Optional theme code for report export styling. Sent in request body only (not in params). */
    @JsonProperty("theme")
    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    /** Optional report template code for export. Sent in request body only (not in params). */
    @JsonProperty("template")
    public String getTemplate() {
        return template;
    }

    public void setTemplate(String template) {
        this.template = template;
    }

    /** When true, the PDF is generated as an accessible document (PDF/UA-1). */
    @JsonProperty("accessible")
    public Boolean getAccessible() {
        return accessible;
    }

    public void setAccessible(Boolean accessible) {
        this.accessible = accessible;
    }

    @Override
    public String toString() {
        return "ReportExportRequest{" +
                "params=" + params +
                ", data=" + data +
                ", lang='" + lang + '\'' +
                ", timezone='" + timezone + '\'' +
                ", format=" + format +
                ", includeAttachments=" + includeAttachments +
                ", excludePages=" + excludePages +
                ", tempDataId=" + tempDataId +
                ", theme='" + theme + '\'' +
                ", template='" + template + '\'' +
                ", accessible=" + accessible +
                '}';
    }
}